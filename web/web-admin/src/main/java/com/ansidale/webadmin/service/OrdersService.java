package com.ansidale.webadmin.service;

import com.ansidale.entity.Orders;
import com.ansidale.utils.allenum.OrderEnum;
import com.ansidale.webadmin.vo.OrderVo;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;

/**
* @author gzh
* @description 针对表【orders(订单表)】的数据库操作Service
* @createDate 2025-08-21 13:55:02
*/
public interface OrdersService extends IService<Orders> {

    IPage<OrderVo>  getOrders(Long id,OrderEnum status, Long userId, String outTradeNo, Integer pageNum, Integer pageSize);

    OrderVo updateTrackingNumber(Long orderId, String trackingNumber);
}
