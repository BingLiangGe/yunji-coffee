package com.yunji.order.emuns;

import lombok.Getter;

@Getter
public enum ReadStatus {
    READ(1, "已读"),
    UNREAD(2, "未读");
    private final Integer code;
    private final String text;

    ReadStatus(Integer code, String text) {
        this.code = code;
        this.text = text;
    }

}
