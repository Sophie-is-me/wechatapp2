package com.ansidale.webapp.service.impl;


import com.ansidale.entity.UserAddress;
import com.ansidale.webapp.mapper.UserAddressMapper;
import com.ansidale.webapp.service.UserAddressService;
import com.ansidale.webapp.service.impl.ProvinceInfoServiceImpl;
import com.ansidale.webapp.vo.UserAddressVo;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserAddressServiceImpl extends ServiceImpl<UserAddressMapper, UserAddress>
        implements UserAddressService {

    @Autowired
    private UserAddressMapper userAddressMapper;
    // 依赖写好的省市区缓存 Service
    @Autowired
    private ProvinceInfoServiceImpl provinceInfoService;

    @Override
    public List<UserAddressVo> addresslist(Long userId) {
        // 1. 查出用户的所有收货地址
        List<UserAddress> addressList = userAddressMapper.selectList(
                new QueryWrapper<UserAddress>().eq("user_id", userId)
        );

        // 2. 转换为 VO，补全省市区名称
        return addressList.stream().map(address -> {
            UserAddressVo vo = new UserAddressVo();
            vo.setId(address.getId());
            vo.setReceiver(address.getReceiver());
            vo.setPhone(address.getPhone());
            // 从缓存获取省市区名称
            vo.setProvince(provinceInfoService.getProvinceName(address.getProvinceId()));
            vo.setCity(provinceInfoService.getCityName(address.getCityId()));
            vo.setCounty(provinceInfoService.getDistrictName(address.getCountyId()));
            return vo;
        }).collect(Collectors.toList());
    }
}





