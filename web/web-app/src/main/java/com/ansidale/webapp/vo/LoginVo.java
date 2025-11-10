package com.ansidale.webapp.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@Schema(title = "登录信息")
@Data
@NoArgsConstructor
public class LoginVo {
    @Schema(description = "手机号")
    private String phone;

    @Schema(description = "密码")
    private String password;

    @Schema(description = "验证码key")
    private String captchaKey;

    @Schema(description = "验证码code")
    private String captchaCode;
}
