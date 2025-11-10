package com.ansidale.webapp.vo;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.fasterxml.jackson.annotation.JsonIgnore;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

@Data
public class UserAddressVo {
    /**
     * 地址ID
     */
    @Schema(description = "地址ID")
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
    @Schema(description = "省份")
    private String province;

    /**
     * 城市ID，可选字段，逻辑外键
     */
    @Schema(description = "城市")
    private String city;

    /**
     * 区县ID，可选字段，逻辑外键
     */
    @Schema(description = "区县")
    private String county;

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
