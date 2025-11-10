package com.ansidale.webadmin.service.impl;


import com.ansidale.entity.UserAddress;
import com.ansidale.webadmin.mapper.UserAddressMapper;
import com.ansidale.webadmin.service.UserAddressService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
* @author gzh
* @description 针对表【user_address(用户收货地址表)】的数据库操作Service实现
* @createDate 2025-08-21 13:55:20
*/
@Service
public class UserAddressServiceImpl extends ServiceImpl<UserAddressMapper, UserAddress>
    implements UserAddressService {

}




