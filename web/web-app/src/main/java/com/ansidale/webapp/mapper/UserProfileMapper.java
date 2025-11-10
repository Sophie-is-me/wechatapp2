package com.ansidale.webapp.mapper;


import com.ansidale.entity.UserProfile;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;

/**
* @author gzh
* @description 针对表【user_profile(用户个人资料表)】的数据库操作Mapper
* @createDate 2025-08-21 14:32:01
* @Entity com.ansidale.webapp.com.ansidale.webapp.UserProfile
*/
public interface UserProfileMapper extends BaseMapper<UserProfile> {

    UserProfile selectOneByPhone(String phone);
}




