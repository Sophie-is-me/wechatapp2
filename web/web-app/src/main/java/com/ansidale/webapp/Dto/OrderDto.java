package com.ansidale.webapp.Dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class OrderDto {
    @NotNull(message = "商品ID不能为空")
    @Min(value = 1, message = "商品ID必须大于0")
    private Long productId;

    @NotNull(message = "商品数量不能为空")
    @Min(value = 1, message = "商品数量必须大于0")
    private Integer count;

    @NotNull(message = "地址ID不能为空")
    @Min(value = 1, message = "地址ID必须大于0")
    private Integer addressId;



}
