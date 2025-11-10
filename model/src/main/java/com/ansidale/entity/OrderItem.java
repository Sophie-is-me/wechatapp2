package com.ansidale.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableField;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import java.io.Serializable;
import java.math.BigDecimal;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * 订单明细表（逻辑外键）
 * @TableName order_item
 */
@TableName(value ="order_item")
@Data
@Accessors(chain = true)//
public class OrderItem implements Serializable {
    /**
     * 订单明细ID
     */
    @Schema(description = "订单明细ID")
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 订单ID，逻辑外键，关联orders表
     */
    @Schema(description = "订单ID")
    private Long orderId;

    /**
     * 商品ID，逻辑外键，关联product表
     */
    @Schema(description = "商品ID")
    private Long productId;

    /**
     * 商品数量
     */
    @Schema(description = "商品数量")
    private Integer productCount;

    /**
     * 下单时的商品单价
     */
    @Schema(description = "下单时的商品单价")
    private BigDecimal productPrice;

    /**
     * 下单时商品所需积分
     */
    @Schema(description = "下单时商品所需积分")
    private Integer productPoints;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}