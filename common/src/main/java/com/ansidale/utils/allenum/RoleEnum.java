package com.ansidale.utils.allenum;

import lombok.Getter;

public enum RoleEnum {
    USER("user", "普通用户"),
    ADMIN("admin", "管理员");

    @Getter
    private final String code;
    @Getter
    private final String desc;

    RoleEnum(String code, String desc) {
        this.code = code;
        this.desc = desc;
    }

}

