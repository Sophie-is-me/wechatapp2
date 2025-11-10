package com.ansidale.webadmin.mapper;

import com.ansidale.entity.Orders;
import com.ansidale.webadmin.vo.OrderVo;
import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.apache.ibatis.annotations.Select;

/**
* @author gzh
* @description 针对表【orders(订单表)】的数据库操作Mapper
* @createDate 2025-08-21 13:55:02
* @Entity com.ansidale.webadmin.com.ansidale.webadmin.Orders
*/
public interface OrdersMapper extends BaseMapper<Orders> {
    OrderVo DataEcho(Long orderId);

}




