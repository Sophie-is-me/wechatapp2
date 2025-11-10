package com.ansidale.webapp.controller;


import com.ansidale.utils.allresult.Result;
import com.ansidale.webapp.service.impl.WxPayServiceImpl;
import com.wechat.pay.java.core.notification.NotificationParser;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/pay")
@Tag(name = "微信支付接口")
public class WxPayController {

    @Autowired
    private WxPayServiceImpl wxPayServiceImpl;

    @PostMapping("/jsapi")
    @Operation(summary = "创建微信支付订单")
    public Result<Map<String,Object>> createOrder(@RequestParam(value = "productId") Long productId) throws IOException {
        return Result.success(wxPayServiceImpl.createOrder(productId));
    }

    /** 微信支付结果回调 */
    @PostMapping("/notify")
    public String notify(@RequestBody String body) {
        System.out.println("微信支付回调数据：" + body);
        // 这里可用 SDK 的 NotificationParser 验签和解密，然后更新订单状态
        NotificationParser parser = new NotificationParser();
        return "{\"code\":\"SUCCESS\",\"message\":\"OK\"}";
    }
}

