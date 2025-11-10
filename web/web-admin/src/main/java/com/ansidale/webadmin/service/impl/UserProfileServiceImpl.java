package com.ansidale.webadmin.service.impl;


import com.ansidale.entity.UserProfile;
import com.ansidale.utils.allenum.RoleEnum;
import com.ansidale.utils.allresult.BizException;
import com.ansidale.utils.util.PasswordUtil;
import com.ansidale.webadmin.mapper.UserProfileMapper;
import com.ansidale.webadmin.service.UserProfileService;
import com.ansidale.webadmin.vo.LoginVo;
import com.ansidale.webadmin.vo.RegisterVo;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * @author gzh
 * @description 针对表【user_profile(用户个人资料表)】的数据库操作Service实现
 * @createDate 2025-08-21 13:55:28
 */
@Service
public class UserProfileServiceImpl extends ServiceImpl<UserProfileMapper, UserProfile>
        implements UserProfileService {

    @Autowired
    private UserProfileMapper userProfileMapper;

    @Override
    @Transactional
    public int enroll(LoginVo loginVo) {
        UserProfile user = new UserProfile();
        user.setPhone(loginVo.getPhone());
        user.setPassword(PasswordUtil.encryptPassword(loginVo.getPassword())); // 存储加密后的密码
        user.setRole(loginVo.getRole().getCode());
        try {
            return userProfileMapper.insert(user);
        } catch (DuplicateKeyException e) {
            throw new BizException(1004, "用户已存在");
        }
    }

    @Override
    public IPage<UserProfile> getuserList(Integer current, Integer size, RoleEnum role) {
        Page<UserProfile> userProfilePage = new Page<>();
        return userProfileMapper.selectPage(userProfilePage,
                new LambdaQueryWrapper<UserProfile>()
                        .eq(role != null, UserProfile::getRole, role != null ? role.getCode() : null)
                        .orderByDesc(UserProfile::getCreateTime)// 降序排列
        );
    }

    @Override
    public int restore(String phone) {

        return userProfileMapper.restore(phone);


    }
}







