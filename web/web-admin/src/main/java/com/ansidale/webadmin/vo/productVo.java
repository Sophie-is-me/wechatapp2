package com.ansidale.webadmin.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@AllArgsConstructor
@NoArgsConstructor
    public  class productVo {
        @Schema(description = "商品名称")
        private String name;

        @Schema(description = "商品描述")
        private String description;

        @Schema(description = "兑换所需积分")
        private Integer points;

        @Schema(description = "商品现价（支付所需价格）")
        private BigDecimal price;

        @Schema(description = "商品图片URL")
        private String imageUrl;

        @Schema(description = "商品数量")
        private Integer productCount;
    }