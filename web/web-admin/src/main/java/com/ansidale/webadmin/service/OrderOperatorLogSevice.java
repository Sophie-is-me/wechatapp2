package com.ansidale.webadmin.service;

import com.ansidale.entity.OrderOperatorLog;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;

public interface OrderOperatorLogSevice extends IService<OrderOperatorLog> {
    IPage<OrderOperatorLog> getlog(Long orderId, String phone, Integer current, Integer size);
}
