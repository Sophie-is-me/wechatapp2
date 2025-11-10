package com.ansidale.webadmin.vo;

import com.ansidale.utils.allenum.RoleEnum;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(title = "注册信息")
public class LoginVo {
    @NotBlank(message = "手机号不能为空")
    @Pattern(regexp = "^1[3-9]\\d{9}$", message = "手机号格式不正确")
    @Schema(title = "手机号")
    private String phone;

    @NotBlank(message = "密码不能为空")
    @Schema(title = "密码")
    private String password;


    @Schema(title = "用户角色,默认用户")
    private RoleEnum role = RoleEnum.USER;

}



