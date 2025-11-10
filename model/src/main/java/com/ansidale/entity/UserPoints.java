package com.ansidale.entity;

import com.baomidou.mybatisplus.annotation.*;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Date;

import com.fasterxml.jackson.annotation.JsonIgnore;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 用户积分表
 *
 * @TableName user_points
 */
@TableName(value = "user_points")
@Data
public class UserPoints implements Serializable {
    /**
     * 积分记录ID
     */
    @JsonIgnore
    @Schema(description = "积分记录ID")
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 用户ID，逻辑外键
     */
    @Schema(description = "用户ID，逻辑外键")
    private Long userId;

    /**
     * 积分数量
     */
    @Schema(description = "积分数量")
    private Integer points;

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