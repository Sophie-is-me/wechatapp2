package com.ansidale.webapp;

import com.ansidale.entity.OrderItem;
import com.ansidale.entity.Orders;
import com.ansidale.entity.Product;
import com.ansidale.webapp.mapper.OrderItemMapper;
import com.ansidale.webapp.mapper.ProductMapper;
import com.ansidale.webapp.service.OrderItemService;
import com.ansidale.webapp.service.SmsService;
import com.ansidale.webapp.vo.productVo;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class WebAppApplicationTests {

    @Autowired
    private OrderItemMapper orderItemMapper;
    @Autowired
   private ProductMapper productMapper;
    @Autowired
    private SmsService smsService;
    @Test
    void contextLoads() {
        LambdaQueryWrapper<Orders> ordersLambdaQueryWrapper = new LambdaQueryWrapper<>();
        OrderItem orderId = orderItemMapper.selectOne(new QueryWrapper<OrderItem>().eq("order_id", 1L));
        Product product = productMapper.selectById(orderId.getProductId());
        System.out.println(product);

    }
    @Test
    void test(){
        smsService.send("15237357427", "1234");
    }

}
