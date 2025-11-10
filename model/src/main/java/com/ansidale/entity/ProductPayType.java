package com.ansidale.entity;

import com.baomidou.mybatisplus.annotation.*;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Date;

import com.fasterxml.jackson.annotation.JsonIgnore;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 商品支付类型表
 * @TableName product_pay_type
 */
@TableName(value ="product_pay_type")
@Data
public class ProductPayType implements Serializable {
    /**
     * 支付类型id
     */
    @Schema(description = "支付类型id")
    @TableId(type = IdType.AUTO)
    private Integer id;

    /**
     * 支付类型名称
     */
    @Schema(description = "支付类型名称")
    private String typeName;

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

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}