package com.ansidale.webadmin.service.impl;


import com.ansidale.entity.UserPoints;
import com.ansidale.webadmin.mapper.UserPointsMapper;
import com.ansidale.webadmin.service.UserPointsService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
* @author gzh
* @description 针对表【user_points(用户积分表)】的数据库操作Service实现
* @createDate 2025-08-21 13:55:24
*/
@Service
public class UserPointsServiceImpl extends ServiceImpl<UserPointsMapper, UserPoints>
    implements UserPointsService {

}




