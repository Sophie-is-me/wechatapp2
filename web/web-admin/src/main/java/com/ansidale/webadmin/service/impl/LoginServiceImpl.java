package com.ansidale.webadmin.service.impl;

import com.ansidale.entity.UserProfile;
import com.ansidale.utils.util.AssertUtil;
import com.ansidale.utils.loginconfig.JwtUtils;
import com.ansidale.webadmin.mapper.UserProfileMapper;
import com.ansidale.webadmin.service.LoginService;
import com.ansidale.webadmin.vo.LoginResponseVo;
import com.ansidale.webadmin.vo.RegisterVo;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

@Service
public class LoginServiceImpl implements LoginService {


    @Autowired
    private UserProfileMapper userProfileMapper;


    @Override
    public LoginResponseVo login(RegisterVo registerVo) {
        UserProfile user = userProfileMapper.selectOne(
                new LambdaQueryWrapper<UserProfile>()
                        .eq(UserProfile::getPhone, registerVo.getPhone())
        );
        AssertUtil.notNull(user, 1001,"用户不存在或者已禁用");
        AssertUtil.equals(user.getRole(), "admin", 1002, "用户权限不足");
        AssertUtil.checkPassword(registerVo.getPassword(),user.getPassword(),  1003, "密码错误");

        String token = JwtUtils.createToken(user.getId(), user.getPhone());
        return new LoginResponseVo(token, user);
    }

}
