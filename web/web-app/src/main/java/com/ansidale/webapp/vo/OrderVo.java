package com.ansidale.webapp.vo;


import com.ansidale.entity.UserAddress;
import com.baomidou.mybatisplus.annotation.FieldFill;
import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.annotation.JsonIgnore;
import io.swagger.v3.oas.annotations.media.Schema;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class OrderVo {
    @Schema(description = "订单ID")
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;

    @Schema(description = "商户订单号")
    private String outTradeNo;

    @Schema(description = "订单状态")
    private String orderStatus;

    @Schema(description = "订单总价")
    private BigDecimal totalPrice;

    @Schema(description = "订单总积分")
    private Integer totalPoints;
    @Schema(description = "物流单号")
    private String trackingNumber;

    @Schema(description = "创建时间")
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;

    @Schema(description = "收货人姓名")
    private String receiverName;

    /**
     * 收货人手机号
     */
    @Schema(description = "收货人手机号")
    private String phone;

    /**
     * 省份ID，逻辑外键，关联province_info表
     */
    @Schema(description = "省份ID")
    private String province;

    /**
     * 城市ID，可选字段，逻辑外键
     */
    @Schema(description = "城市ID")
    private String  city;

    /**
     * 区县ID，可选字段，逻辑外键
     */
    @Schema(description = "区县ID")
    private String  county;

    /**
     * 详细地址
     */
    @Schema(description = "详细地址")
    private String address;

    @Schema(description = "商品详情")
    private productVo productVo;


}