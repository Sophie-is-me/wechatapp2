package com.ansidale.entity;

import com.baomidou.mybatisplus.annotation.*;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;

import java.io.Serializable;
import java.time.LocalDateTime;

@Data
@TableName("order_operator_log")
public class OrderOperatorLog implements Serializable {

    @Schema(description = "操作日志ID")
    @TableId(type = IdType.AUTO)
    private Long id;

    @Schema(description = "订单ID")
    private Long orderId;

    @Schema(description = "操作员ID")
    private Long operatorId;

    @Schema(description = "操作员手机号")
    private String phone;

    @Schema(description = "备注")
    private String remark;

    @Schema(description = "操作时间")
    @TableField(fill = FieldFill.INSERT_UPDATE)
    private LocalDateTime createdAt;

    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}
