package com.ansidale.webapp.controller;

import com.ansidale.utils.loginconfig.LoginUserHolder;
import com.ansidale.utils.allresult.Result;
import com.ansidale.utils.util.AssertUtil;
import com.ansidale.webapp.Dto.OrderDto;
import com.ansidale.webapp.service.OrdersService;
import com.ansidale.webapp.vo.OrderVo;
import com.baomidou.mybatisplus.core.metadata.IPage;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Tag(name = "订单管理接口")
@RestController
@RequestMapping("/app/orders")
public class OrdersController {
    @Autowired
    private OrdersService ordersService;

    @GetMapping("/orders")
    @Operation(summary = "查询订单(无参返回全部)")
    public Result<IPage<OrderVo>> getOrders(
            @RequestParam(value = "status", required = false) String status,
            @RequestParam(value = "id", required = false) Long id,
            @RequestParam(value = "current",defaultValue = "1") Integer current,
            @RequestParam(value = "size",defaultValue = "10") Integer size) {
        Long userId = LoginUserHolder.getLoginUser().getUserId();// 获取当前用户id
        return Result.success(ordersService.getOrders(userId, status, id,current,size));
    }
    @PostMapping("/orders")
    @Operation(summary = "创建订单")
    public Result<Long> createOrder(@RequestBody @Validated OrderDto orderDto) {
        Long userId = LoginUserHolder.getLoginUser().getUserId();// 获取当前用户id
        return Result.success(ordersService.createOrder(userId, orderDto));
    }

    @DeleteMapping("/orders")
    @Operation(summary = "删除订单")
    public Result<Boolean> deleteOrder(@RequestParam(value = "id") Long id) {
        Long userId = LoginUserHolder.getLoginUser().getUserId();// 获取当前用户id
        return Result.success(ordersService.deleteOrder(userId, id));
    }


}