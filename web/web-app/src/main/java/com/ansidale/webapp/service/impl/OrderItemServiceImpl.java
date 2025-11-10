package com.ansidale.webapp.service.impl;


import com.ansidale.entity.OrderItem;
import com.ansidale.webapp.mapper.OrderItemMapper;
import com.ansidale.webapp.service.OrderItemService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
* @author gzh
* @description 针对表【order_item(订单明细表（逻辑外键）)】的数据库操作Service实现
* @createDate 2025-08-21 14:30:20
*/
@Service
public class OrderItemServiceImpl extends ServiceImpl<OrderItemMapper, OrderItem>
    implements OrderItemService {

}




