package com.ansidale.entity;

import com.baomidou.mybatisplus.annotation.*;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Date;

import com.fasterxml.jackson.annotation.JsonIgnore;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

/**
 * 
 * @TableName province_info
 */
@TableName(value ="province_info")
@Data
public class ProvinceInfo implements Serializable {
    /**
     * 省份id
     */
    @Schema(description = "省份id")
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 省份名称
     */
    @Schema(description = "省份名称")
    private String name;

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

    /**
     * 是否删除
     */
    @Schema(description = "是否删除")
    @JsonIgnore
    @TableLogic
    private Integer isDeleted;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}