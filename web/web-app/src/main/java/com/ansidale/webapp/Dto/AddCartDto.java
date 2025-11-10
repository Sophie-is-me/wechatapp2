package com.ansidale.webapp.Dto;

import com.baomidou.mybatisplus.annotation.TableField;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;

@Data
public class AddCartDto implements Serializable {

    @Schema(description = "商品ID")
    private Long productId;

    /**
     * 商品数量
     */
    @Schema(description = "商品数量")
    private Integer quantity;
    /**
     * 是否选中：1=选中，0=未选中
     */
    @Schema(description = "是否选中")
    private Integer selected;



    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}
