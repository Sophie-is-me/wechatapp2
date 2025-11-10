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
 * @TableName city_info
 */
@TableName(value ="city_info")
@Data
@Schema(description = "区县")
public class CityInfo implements Serializable {
    /**
     * 城市id
     */
    @Schema(description = "城市id")
    @TableId(type = IdType.AUTO)
    private Integer id;

    /**
     * 城市名称
     */
    @Schema(description = "城市名称")
    private String name;

    /**
     * 所属省份id
     */
    @Schema(description = "所属省份id")
    private Integer provinceId;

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