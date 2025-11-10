package com.ansidale.utils.allenum;
import lombok.Getter;

public enum OrderEnum {
    PENDING_PAYMENT("待支付", "订单待付款"),
    PENDING_SHIPMENT("待发货", "订单已发货"),
    PENDING_RECEIPT("待收货", "订单完成"),
    FINISH("已完成", "订单已取消");

    @Getter
    private final String code;
    @Getter
    private final String desc;

     OrderEnum(String code, String desc) {
        this.code = code;
        this.desc = desc;
    }
}
