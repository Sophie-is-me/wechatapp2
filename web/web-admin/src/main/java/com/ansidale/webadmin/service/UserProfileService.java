package com.ansidale.webadmin.service;


import com.ansidale.entity.UserProfile;
import com.ansidale.utils.allenum.RoleEnum;
import com.ansidale.webadmin.vo.LoginVo;
import com.ansidale.webadmin.vo.RegisterVo;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;

/**
* @author gzh
* @description 针对表【user_profile(用户个人资料表)】的数据库操作Service
* @createDate 2025-08-21 13:55:28
*/
public interface UserProfileService extends IService<UserProfile> {

    int enroll(LoginVo loginVo);


    IPage<UserProfile> getuserList(Integer current, Integer size, RoleEnum role);

    int restore(String phone);
}
