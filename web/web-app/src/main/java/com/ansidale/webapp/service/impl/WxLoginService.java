package com.ansidale.webapp.service.impl;

import com.alibaba.fastjson2.JSONObject;
import com.ansidale.entity.UserProfile;
import com.ansidale.utils.loginconfig.JwtUtils;
import com.ansidale.webapp.Dto.WxLoginDto;
import com.ansidale.webapp.mapper.UserProfileMapper;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import java.util.Map;

@Service
public class WxLoginService {
    @Value("${wx.mini-app.appid}")
    private String appId;
    @Value("${wx.mini-app.secret}")
    private String secret;

    @Autowired
    private UserProfileMapper usersMapper;
    public Map<String, Object> loginAndSaveUser(WxLoginDto dto) {
        // 1. 获取 openid 和 session_key
        String url = String.format(
                "https://api.weixin.qq.com/sns/jscode2session?appid=%s&secret=%s&js_code=%s&grant_type=authorization_code",
                appId, secret, dto.getCode());
        WebClient build = WebClient.builder().baseUrl(url).build();//创建 WebClient 对象
        JSONObject data;
        try {
            // 发起 GET 请求，并同步获取结果
            String json = build.get()
                    .retrieve()                     // 执行请求
                    .bodyToMono(String.class)       // 响应体转为 String
                    .block();                       // 阻塞等待结果（同步）
            data = JSONObject.parseObject(json);
        } catch (Exception e) {
            throw new RuntimeException("微信接口调用失败", e);
        }

        String openid = data.getString("openid");
        String sessionKey = data.getString("session_key");
        if (openid == null || sessionKey == null) {
            throw new RuntimeException("微信登录失败，openid或sessionKey为空");
        }

        // 2. 查找或注册用户
        UserProfile user = usersMapper.selectOne(new LambdaQueryWrapper<UserProfile>()
                .eq(UserProfile::getOpenId, openid));

        if (user == null) {
            user = new UserProfile()
                    .setOpenId(openid)
                    .setNickname(dto.getNickName())
                    .setAvatar(dto.getAvatarUrl());
            usersMapper.insert(user);
        } else {
            usersMapper.update(null, new LambdaUpdateWrapper<UserProfile>()
                    .eq(UserProfile::getOpenId, openid)
                    .set(UserProfile::getNickname, dto.getNickName())
                    .set(UserProfile::getAvatar, dto.getAvatarUrl()));
            // 刷新 user 对象
            user.setNickname(dto.getNickName());
            user.setAvatar(dto.getAvatarUrl());
        }
        // 3. 生成 JWT token
        String token = JwtUtils.createToken(user.getId(), openid);

        // 4. 返回结果
        return Map.of("token", token, "user", user);
    }
}
