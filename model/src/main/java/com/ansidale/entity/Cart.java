package com.ansidale.entity;

import com.baomidou.mybatisplus.annotation.*;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Date;

import com.fasterxml.jackson.annotation.JsonIgnore;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 购物车表
 * @TableName cart
 */
@TableName(value ="cart")
@Data
@Schema(description = "购物车")
public class Cart implements Serializable {
    /**
     * 购物车ID
     */
    @JsonIgnore
    @Schema(description = "购物车ID")
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 用户ID，逻辑外键
     */
    @Schema(description = "用户ID")
    private Long userId;

    /**
     * 商品ID，逻辑外键
     */
    @Schema(description = "商品ID")
    private Long productId;

    /**
     * 商品数量
     */
    @Schema(description = "商品数量")
    private Integer quantity;

    /**
     * 是否选中：1=选中，0=未选中
     */
    @Schema(description = "是否选中")
    private Integer selected;

    /**
     * 该商品总价（单价*数量）
     */
    @Schema(description = "该商品总价")
    private BigDecimal totalPrice;

    /**
     * 该商品总积分（商品积分*数量）
     */
    @Schema(description = "该商品总积分")
    private Integer totalPoints;

    /**
     * 创建时间
     */
    @Schema(description = "创建时间")
    @JsonIgnore
    private LocalDateTime createTime;

    /**
     * 更新时间
     */
    @Schema(description = "更新时间")
    @JsonIgnore
    private LocalDateTime updateTime;


    @TableField(exist = false)
    private static final long serialVersionUID = 1L;

}