package com.ansidale.webadmin.mapper;

import com.ansidale.entity.UserProfile;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Update;

/**
* @author gzh
* @description 针对表【user_profile(用户个人资料表)】的数据库操作Mapper
* @createDate 2025-08-21 13:55:28
* @Entity com.ansidale.webadmin.com.ansidale.webadmin.UserProfile
*/
public interface UserProfileMapper extends BaseMapper<UserProfile> {




    @Update("update user_profile set is_delete = 0 where phone = #{phone}")
    int restore(String phone);
}




