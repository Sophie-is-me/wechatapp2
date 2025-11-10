package com.ansidale.webapp.service;


import com.ansidale.entity.UserProfile;
import com.ansidale.webapp.vo.RegisterVo;
import com.baomidou.mybatisplus.extension.service.IService;

/**
* @author gzh
* @description 针对表【user_profile(用户个人资料表)】的数据库操作Service
* @createDate 2025-08-21 14:32:01
*/
public interface UserProfileService extends IService<UserProfile> {



    int enroll(RegisterVo registerVo);

    void updateAvatar(Long userId, String s);

    boolean updatePassword(Long userId, String oldPassword, String newPassword);

}
