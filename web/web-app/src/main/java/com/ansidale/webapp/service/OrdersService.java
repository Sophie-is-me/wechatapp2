package com.ansidale.webapp.service;


import com.ansidale.entity.Orders;
import com.ansidale.webapp.Dto.OrderDto;
import com.ansidale.webapp.vo.OrderVo;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.service.IService;
import com.fasterxml.jackson.core.JsonProcessingException;
import jakarta.validation.constraints.Size;

import java.util.List;

/**
* @author gzh
* @description 针对表【orders(订单表)】的数据库操作Service
* @createDate 2025-08-21 14:30:25
*/
public interface OrdersService extends IService<Orders> {

    IPage<OrderVo> getOrders(Long userId, String status, Long id, Integer current, Integer size) ;

    Long createOrder(Long userId, OrderDto orderDto);

    Boolean deleteOrder(Long userId, Long id);
}
