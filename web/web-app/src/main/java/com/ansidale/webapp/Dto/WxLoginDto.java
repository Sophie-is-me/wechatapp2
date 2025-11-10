package com.ansidale.webapp.Dto;

import lombok.Data;

@Data
public class WxLoginDto {
    private String code;       // wx.login() 拿到的临时登录凭证
    private String nickName;   // 用户昵称
    private String avatarUrl;  // 用户头像 URL
}

