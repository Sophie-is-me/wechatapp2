package com.ansidale.entity;

import com.baomidou.mybatisplus.annotation.*;

import java.io.Serializable;
import java.time.LocalDateTime;

import com.fasterxml.jackson.annotation.JsonIgnore;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;
import lombok.experimental.Accessors;

/**
 * 用户个人资料表
 *
 * @TableName user_profile
 */
@TableName(value = "user_profile")
@Data
@Accessors(chain = true)
public class UserProfile implements Serializable {
    /**
     * 用户ID
     */

    @Schema(description = "用户ID")
    @TableId(type = IdType.AUTO)
    private Long id;

    /**
     * 真实姓名
     */
    @Schema(description = "真实姓名")
    private String realName;

    /**
     * 昵称
     */
    @Schema(description = "昵称")
    private String nickname;


    @Schema(description = "用户密码")
    @JsonIgnore
    private String password;

    /**
     * 手机号
     */
    @NotBlank(message = "手机号不能为空")
    @Pattern(
            regexp = "^1[3-9]\\d{9}$",
            message = "手机号格式不正确"
    )
    @Schema(description = "手机号")
    private String phone;

    /**
     * 头像URL
     */
    @Schema(description = "头像URL")
    private String avatar;

    /**
     * 生日
     */
    @Schema(description = "生日")
    private LocalDateTime birthday;

    /**
     * 身份证号
     */
    @NotBlank(message = "身份证号不能为空")
    @Pattern(
            regexp = "^[1-9]\\d{5}(18|19|20)\\d{2}((0[1-9])|(1[0-2]))(([0-2][1-9])|(10|20|30|31))\\d{3}[0-9Xx]$",
            message = "身份证号码格式不正确")
    @Schema(description = "身份证号")
    private String idCard;

    /**
     * 性别
     */
    @Schema(description = "性别")
    private Object gender;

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



    @Schema(description = "用户角色")
    private String role;


    @Schema(description = "用户状态：0=正常，1=已禁用")
    @TableLogic
    private Integer isDelete;

    @Schema(description = "微信openId")
    private String openId;


    @TableField(exist = false)
    private static final long serialVersionUID = 1L;
}