package com.ansidale.webapp.service.impl;


import com.ansidale.entity.UserPoints;
import com.ansidale.webapp.mapper.UserPointsMapper;
import com.ansidale.webapp.service.UserPointsService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
* @author gzh
* @description 针对表【user_points(用户积分表)】的数据库操作Service实现
* @createDate 2025-08-21 14:31:50
*/
@Service
public class UserPointsServiceImpl extends ServiceImpl<UserPointsMapper, UserPoints>
    implements UserPointsService {

}




