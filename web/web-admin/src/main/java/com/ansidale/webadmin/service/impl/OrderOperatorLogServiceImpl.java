package com.ansidale.webadmin.service.impl;

import com.ansidale.entity.OrderOperatorLog;
import com.ansidale.webadmin.mapper.OrderOperatorLogMapper;
import com.ansidale.webadmin.service.OrderOperatorLogSevice;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class OrderOperatorLogServiceImpl extends ServiceImpl<OrderOperatorLogMapper, OrderOperatorLog> implements OrderOperatorLogSevice {

    @Autowired
    private OrderOperatorLogMapper orderOperatorLogMapper;

    @Override
    public IPage<OrderOperatorLog> getlog(Long orderId, String phone, Integer current, Integer size) {
        Page<OrderOperatorLog> page = new Page<>(current, size);// 创建分页对象
        LambdaQueryWrapper<OrderOperatorLog> wrapper = new LambdaQueryWrapper<OrderOperatorLog>()
                .eq(orderId != null, OrderOperatorLog::getOrderId, orderId)
                .eq(phone != null, OrderOperatorLog::getPhone, phone)
                .orderByDesc(OrderOperatorLog::getCreatedAt);// 根据创建时间倒序排序
        return orderOperatorLogMapper.selectPage(page, wrapper);

    }
}
