package com.ansidale.webapp.service;


import com.ansidale.entity.UserAddress;
import com.ansidale.webapp.vo.UserAddressVo;
import com.baomidou.mybatisplus.extension.service.IService;

import java.util.List;

/**
* @author gzh
* @description 针对表【user_address(用户收货地址表)】的数据库操作Service
* @createDate 2025-08-21 14:31:44
*/
public interface UserAddressService extends IService<UserAddress> {

    List<UserAddressVo> addresslist(Long userId);
}
