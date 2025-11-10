package com.ansidale.webadmin.service.impl;


import com.ansidale.entity.OrderItem;
import com.ansidale.webadmin.mapper.OrderItemMapper;
import com.ansidale.webadmin.service.OrderItemService;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.stereotype.Service;

/**
* @author gzh
* @description 针对表【order_item(订单明细表（逻辑外键）)】的数据库操作Service实现
* @createDate 2025-08-21 13:54:55
*/
@Service
public class OrderItemServiceImpl extends ServiceImpl<OrderItemMapper, OrderItem>
    implements OrderItemService {

}




