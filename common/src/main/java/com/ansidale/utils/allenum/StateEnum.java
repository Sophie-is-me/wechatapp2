package com.ansidale.utils.allenum;

import lombok.Getter;

public enum StateEnum {
    DISABLED(0),
    ENABLED(1);

    @Getter
    private final int value;

    StateEnum(int value) {
        this.value = value;
    }
}
