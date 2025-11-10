package com.ansidale.webadmin.service.impl;


import com.ansidale.entity.OrderItem;
import com.ansidale.entity.Orders;
import com.ansidale.entity.Product;
import com.ansidale.utils.allenum.OrderEnum;
import com.ansidale.utils.util.AssertUtil;
import com.ansidale.webadmin.config.OrderLog;
import com.ansidale.webadmin.mapper.OrderItemMapper;
import com.ansidale.webadmin.mapper.OrdersMapper;
import com.ansidale.webadmin.mapper.ProductMapper;
import com.ansidale.webadmin.mapper.UserAddressMapper;
import com.ansidale.webadmin.service.OrdersService;
import com.ansidale.webadmin.vo.OrderVo;
import com.ansidale.webadmin.vo.productVo;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.*;
import java.util.stream.Collectors;

/**
 * @author gzh
 * @description 针对表【orders(订单表)】的数据库操作Service实现
 * @createDate 2025-08-21 13:55:02
 */
@Service
public class OrdersServiceImpl extends ServiceImpl<OrdersMapper, Orders>
        implements OrdersService {

    @Autowired
    private OrdersMapper ordersMapper;
    @Autowired
    private OrderItemMapper orderItemMapper;
    @Autowired
    private ProductMapper productMapper;

    @Override
    public IPage<OrderVo> getOrders( Long id,OrderEnum status, Long userId, String outTradeNo,
                                    Integer pageNum, Integer pageSize) {
        // 1. 默认分页参数
        int page = (pageNum == null || pageNum < 1) ? 1 : pageNum;//当前页码
        int size = (pageSize == null || pageSize < 1) ? 10 : pageSize;//页面大小
        Page<Orders> ordersPage = new Page<>(page, size);
        //AssertUtil.notNull(status, 500, "订单状态不能为空");
        // 2. 构建动态查询条件
        LambdaQueryWrapper<Orders> wrapper = new LambdaQueryWrapper<Orders>()
                .eq(status != null, Orders::getOrderStatus, status != null ? status.getCode() : null)
                .eq(outTradeNo != null, Orders::getOutTradeNo, outTradeNo)
                .eq(userId != null, Orders::getUserId, userId)
                .eq(id != null, Orders::getId, id)
                .orderByDesc(Orders::getCreateTime); // 可根据需求排序
        // 3. 分页查询订单列表
        IPage<Orders> pagedOrders = ordersMapper.selectPage(ordersPage, wrapper);

        if (pagedOrders.getRecords().isEmpty()) {
            return new Page<>(page, size, 0); // 空页
        }

        List<Orders> ordersList = pagedOrders.getRecords();
        // 5. 批量查询订单
        List<Long> orderIds = ordersList.stream()
                .map(Orders::getId)
                .collect(Collectors.toList());//批量查询所有订单id
        List<OrderItem> orderItems = orderItemMapper.selectList(
                new QueryWrapper<OrderItem>().in("order_id", orderIds)
        );//批量查询所有订单

        // 6. 批量查询产品
        Set<Long> productIds = orderItems.stream()
                .map(OrderItem::getProductId)
                .collect(Collectors.toSet());//批量查询所有商品id
        Map<Long, Product> productMap = productIds.isEmpty() ? new HashMap<>() : productMapper.selectBatchIds(productIds)
                .stream().collect(Collectors.toMap(Product::getId, p -> p));

        // 7. 组装 OrderVo
        List<OrderVo> orderVoList = ordersList.stream().map(order -> {
            OrderVo vo = new OrderVo();
            BeanUtils.copyProperties(order, vo);
            orderItems.stream()
                    .filter(item -> item.getOrderId().equals(order.getId()))
                    .findFirst()
                    .ifPresent(item -> {
                        Product product = productMap.get(item.getProductId());
                        if (product != null) {
                            productVo pVo = new productVo();
                            BeanUtils.copyProperties(product, pVo);
                            pVo.setProductCount(item.getProductCount());
                            vo.setProductVo(pVo);
                        }
                    });
            return vo;
        }).collect(Collectors.toList());

        // 8. 返回分页结果
        Page<OrderVo> resultPage = new Page<>(page, size, pagedOrders.getTotal());
        resultPage.setRecords(orderVoList);

        return resultPage;
    }

    @Transactional
    @Override
    public OrderVo updateTrackingNumber(Long orderId, String trackingNumber) {

// 1. 更新订单
        int update = ordersMapper
                .update(null, new LambdaUpdateWrapper<Orders>()
                        .eq(Orders::getId, orderId)
                        .set(Orders::getTrackingNumber, trackingNumber)
                        .set(Orders::getOrderStatus, "待收货")
                );
        AssertUtil.notzero(update, 500, "更新失败");
        // 2. 查询订单，数据回显
        return ordersMapper.DataEcho(orderId);
    }


}




