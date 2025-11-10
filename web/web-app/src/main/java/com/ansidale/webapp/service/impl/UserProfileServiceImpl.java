package com.ansidale.webapp.service.impl;


import com.ansidale.entity.UserProfile;
import com.ansidale.utils.util.AssertUtil;
import com.ansidale.utils.util.PasswordUtil;
import com.ansidale.webapp.mapper.UserProfileMapper;
import com.ansidale.webapp.service.UserProfileService;
import com.ansidale.webapp.vo.RegisterVo;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;


/**
 * @author gzh
 * @description 针对表【user_profile(用户个人资料表)】的数据库操作Service实现
 * @createDate 2025-08-21 14:32:01
 */
@Service
public class UserProfileServiceImpl extends ServiceImpl<UserProfileMapper, UserProfile>
        implements UserProfileService {
    @Autowired
    private UserProfileMapper userProfileMapper;
    @Autowired
    private StringRedisTemplate stringRedisTemplate;


    @Override
    public int enroll(RegisterVo registerVo) {

        AssertUtil.notNull(registerVo.getCaptchaCode(), 10001, "填入验证码");
        String code = stringRedisTemplate.opsForValue().get(registerVo.getCaptchaKey());// 获取验证码

        AssertUtil.notNull(code, 10002, "验证码已过期");

        AssertUtil.equals(code, registerVo.getCaptchaCode().toLowerCase(), 10003, "验证码不匹配");
        UserProfile userProfile = userProfileMapper.selectOneByPhone(registerVo.getPhone());

        AssertUtil.Null(userProfile, 1004, "用户已存在");
        UserProfile user = new UserProfile()
                .setPhone(registerVo.getPhone());
        // 对密码进行加密
        user.setPassword(PasswordUtil.encryptPassword(registerVo.getPassword())); // 存储加密后的密码
        return userProfileMapper.insert(user);// 新增

    }

    @Override
    public void updateAvatar(Long userId, String s) {
        UserProfile userProfile = new UserProfile()
        .setId(userId)
        .setAvatar(s); // 设置头像 URL
        // updateById 只会更新非 null 字段
        AssertUtil.notzero(userProfileMapper.updateById(userProfile), 40001, "更新失败");
    }

    @Override
    public boolean updatePassword(Long userId, String oldPassword, String newPassword) {
        UserProfile user = userProfileMapper.selectById(userId);
        if (user == null) return false;
        System.out.println(user.getPassword());
        // 验证旧密码
        if (!PasswordUtil.checkPassword(oldPassword, user.getPassword())) {
            return false;
        }
        // 新密码加密
        user.setPassword(PasswordUtil.encryptPassword(newPassword));
        // 更新数据库
        return userProfileMapper.updateById(user) > 0;
    }


}





