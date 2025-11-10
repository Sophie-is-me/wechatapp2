package com.ansidale.webadmin.Controller;


import com.ansidale.entity.Orders;
import com.ansidale.utils.allenum.OrderEnum;
import com.ansidale.utils.allresult.Result;
import com.ansidale.webadmin.config.OrderLog;
import com.ansidale.webadmin.service.OrderOperatorLogSevice;
import com.ansidale.webadmin.service.OrdersService;
import com.ansidale.webadmin.vo.OrderVo;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.conditions.update.LambdaUpdateChainWrapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@Tag(name = "订单管理接口")
@RestController
@RequestMapping("/admin/logistics")
public class LogisticsController {

    @Autowired
    private OrdersService ordersService;
    @GetMapping("/orders")
    @Operation(summary = "根据条件分页查询订单")
    public Result<IPage<OrderVo>> getOrders(
            @RequestParam(value = "id", required = false) Long id,
            @RequestParam(value = "status", required = false) OrderEnum status
            , @RequestParam(value = "userId", required = false) Long userId,
            @RequestParam(value = "outTradeNo", required = false) String outTradeNo
            , @RequestParam(value = "pageNum", required = false, defaultValue = "1") Integer pageNum,
            @RequestParam(value = "pageSize", required = false, defaultValue = "10") Integer pageSize
    ) {
        return Result.success(ordersService.getOrders(id,status, userId, outTradeNo, pageNum, pageSize));
    }
    @PostMapping("/update")
    @OrderLog(remark = "填写物流单号")
    @Operation(summary = "填写物流单号（自动更新订单状态为已发货）")
    public Result<OrderVo> update(@RequestParam Long orderId,
                                  @RequestParam String trackingNumber) {
        return Result.success(ordersService.updateTrackingNumber(orderId, trackingNumber));
    }
    @PostMapping("/updateOrderStatus")
    @Operation(summary = "修改订单状态")
    @OrderLog(remark = "修改订单状态")
    public Result<Boolean> updateOrderStatus(@RequestParam("orderId") Long orderId,
                                             @RequestParam("orderEnum") OrderEnum orderEnum
    ) {
        return Result.success(new LambdaUpdateChainWrapper<Orders>(ordersService.getBaseMapper())
                .eq(Orders::getId, orderId)
                .set(Orders::getOrderStatus, orderEnum.getCode())
                .update());
    }
    @DeleteMapping("/delete")
    @Operation(summary = "取消订单")
    @OrderLog(remark = "取消订单")
    public Result<Boolean> delete(@RequestParam("orderId") Long orderId) {
        return Result.success(ordersService.removeById(orderId));
    }
}
