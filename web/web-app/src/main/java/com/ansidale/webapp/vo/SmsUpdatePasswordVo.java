package com.ansidale.webapp.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@Schema(title = "通过短信验证码修改密码")
@Data
@NoArgsConstructor
public class SmsUpdatePasswordVo {
    @Schema(description = "手机号")
    private String phone;

    @Schema(description = "密码")
    private String newPassword;

    @Schema(description = "验证码")
    private String smsCode;

}
