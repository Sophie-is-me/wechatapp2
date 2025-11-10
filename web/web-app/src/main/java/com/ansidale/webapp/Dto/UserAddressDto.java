package com.ansidale.webapp.Dto;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.annotation.JsonIgnore;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserAddressDto {
    @JsonIgnore
    @Schema(description = "地址ID")
    @TableId(type = IdType.AUTO)
    private Long id;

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
     * 是否默认地址：1=默认，0=非默认
     */
    @Schema(description = "是否默认地址")
    private Integer isDefault;
}
