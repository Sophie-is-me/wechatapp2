package com.ansidale.webadmin.Controller;

import com.ansidale.entity.OrderOperatorLog;
import com.ansidale.utils.allresult.Result;
import com.ansidale.utils.loginconfig.LoginUserHolder;
import com.ansidale.utils.util.AssertUtil;
import com.ansidale.webadmin.service.OrderOperatorLogSevice;
import com.baomidou.mybatisplus.core.conditions.update.LambdaUpdateWrapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@Tag(name = "订单日志接口")
@RestController
@RequestMapping("/admin/orderLog")
public class OrderLogController {

    @Autowired
    private OrderOperatorLogSevice orderOperatorLogSevice;



    @GetMapping("/getOrderLog")
    @Operation(summary = "根据条件分页查询订单操作日志")
    public Result<IPage<OrderOperatorLog>> getOrderLog(@RequestParam(name = "orderId", required = false) Long orderId,
                                                       @RequestParam(name = "phone", required = false) String phone,
                                                       @RequestParam(value = "current", required = false, defaultValue = "1") Integer current,
                                                       @RequestParam(value = "size", required = false, defaultValue = "10") Integer size) {
        return Result.success(orderOperatorLogSevice.getlog(orderId, phone, current, size));
    }

    @PostMapping("/setOrderLogRemark")
    @Operation(summary = "修改订单操作日志备注")
    public Result<Boolean> setOrderLogRemark(@RequestParam("id") Long id,
                                             @RequestParam("remark") String remark) {
        Long userId = LoginUserHolder.getLoginUser().getUserId();
        AssertUtil.notNull(userId, 400, "未登录");
        return Result.success(orderOperatorLogSevice.update(new LambdaUpdateWrapper<OrderOperatorLog>()
                .eq(OrderOperatorLog::getId, id)
                .eq(OrderOperatorLog::getOperatorId, userId)
                .set(OrderOperatorLog::getRemark, remark)
                .set(OrderOperatorLog::getCreatedAt, LocalDateTime.now())));

    }


}
