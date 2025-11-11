package com.ansidale.utils.loginconfig;

import lombok.Getter;

public class LoginUser {
    @Getter
    private  final Long userId;
    @Getter
    private final String openId;

    public LoginUser(Long userId, String openId) {
        this.userId = userId;
        this.openId = openId;
    }

    public String getPhone() {
        return null;
    }
}
