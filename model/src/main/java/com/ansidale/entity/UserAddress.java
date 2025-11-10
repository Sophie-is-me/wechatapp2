package com.ansidale.entity;

import com.baomidou.mybatisplus.annotation.*;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Date;

import com.fasterxml.jackson.annotation.JsonIgnore;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 用户收货地址表
 * @TableName user_address
 */
@TableName(value ="user_address")
@Data
public class UserAddress implements Serializable {
    /**
     * 地址ID
     */
    @JsonIgnore
    @Schema(description = "地址ID")
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 用户ID，逻辑外键
     */

    @Schema(description = "用户ID")
    private Long userId;

    /**
     * 收货人姓名
     */
    @Schema(description = "收货人姓名")
    private String receiver;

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