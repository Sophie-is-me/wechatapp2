package com.ansidale.entity;

import com.baomidou.mybatisplus.annotation.*;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Date;

import com.fasterxml.jackson.annotation.JsonIgnore;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * 订单表
 *
 * @TableName orders
 */
@TableName(value = "orders")
@Data
@Accessors(chain = true)
public class Orders implements Serializable {
    /**
     * 订单ID
     */
    @Schema(description = "订单ID")
    @TableId(type = IdType.AUTO)
    private Long id;

    @Schema(description = "商户订单号")
    private String outTradeNo;
    /**
     * 用户ID
     */
    @JsonIgnore
    @Schema(description = "用户ID")
    private Long userId;

    /**
     * 订单状态：0待付款，1已付款，2已发货，3已完成，4已取消
     */
    @Schema(description = "订单状态")
    private String orderStatus;

    /**
     * 订单总价
     */
    @Schema(description = "订单总价")
    private BigDecimal totalPrice;

    /**
     * 订单总积分
     */

    @Schema(description = "订单总积分")
    private Integer totalPoints;

    @Schema(description = "物流单号")
    private String trackingNumber;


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
    private Long provinceId;

    /**
     * 城市ID，可选字段，逻辑外键
     */
    @Schema(description = "城市ID")
    private Long cityId;

    /**
     * 区县ID，可选字段，逻辑外键
     */
    @Schema(description = "区县ID")
    private Long countyId;

    /**
     * 详细地址
     */
    @Schema(description = "详细地址")
    private String address;


    @Schema(description = "创建时间")
    @JsonIgnore
    @TableField(fill = FieldFill.INSERT)
    private LocalDateTime createTime;


    /**
     * 更新时间
     */
    @Schema(description = "更新时间")
    @JsonIgnore
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime updateTime;


    @TableField(exist = false)
    private static final long serialVersionUID = 1L;


}