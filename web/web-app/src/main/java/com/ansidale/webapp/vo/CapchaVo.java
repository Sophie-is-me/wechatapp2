package com.ansidale.webapp.vo;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.swing.*;

@Data
@NoArgsConstructor
@Schema(title = "图像验证码")
public class CapchaVo {

    @Schema(description = "验证码图片信息")
    private String img;

    @Schema(description = "验证码")
    private String code;

    public CapchaVo(String img, String code) {
        this.img = img;
        this.code = code;
    }
}
