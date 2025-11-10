package com.ansidale.entity;

import com.baomidou.mybatisplus.annotation.*;
import com.fasterxml.jackson.annotation.JsonIgnore;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Date;


import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

/**
 * 商品表
 * @TableName product
 */
@TableName(value ="product")
@Data
public class Product implements Serializable {
    /**
     * 商品ID
     */
    @Min(value = 1, message = "商品ID不能小于1")
    @Schema(description = "商品ID")
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 商品名称
     */
    @NotNull
    @Schema(description = "商品名称")
    private String name;

    /**
     * 商品描述
     */
    @NotNull
    @Schema(description = "商品描述")
    private String description;

    /**
     * 兑换所需积分
     */
    @NotBlank
    @Min(value = 0, message = "兑换所需积分不能小于0")
    @Schema(description = "兑换所需积分")
    private Integer points;

    /**
     * 商品现价（支付所需价格）
     */
    @NotBlank
    @Min(value = 0, message = "商品现价不能小于0")
    @Schema(description = "商品现价（支付所需价格）")
    private BigDecimal price;

    /**
     * 支付类型：1=积分，2=积分+现金
     */
    @Schema(description = "支付类型：1=积分，2=积分+现金")
    private Integer payType;

    /**
     * 商品图片URL
     */
    @Schema(description = "商品图片URL")
    private String imageUrl;

    /**
     * 库存数量
     */
    @Min(value = 0, message = "库存数量不能小于0")
    @NotBlank
    @Schema(description = "库存数量")
    private Integer stock;

    /**
     * 创建时间
     */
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


    @Schema(description = "商品上下架状态：0=上架，1=下架")
    @TableLogic
    private Integer isDeleted;


    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}