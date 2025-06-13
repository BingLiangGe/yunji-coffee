package com.yunji.order.emuns;

import lombok.Getter;

/**
 * @Project: yunji-coffee
 * @Package: com.yunji.order.emuns
 * @Title: OrderStatus
 * @Description: 订单状态
 * <p>
 * History:
 * Date                     Version     Author          Summary
 * ============================================================
 * 2024-04-10 15:26:19      V1.0        HuaAo       新建类
 */
@Getter
public enum OrderMakeStatusEnum {
    WAIT(0, "等待中"),
    MAKING(1, "制作中"),
    FINISH(2, "已完成"),
    PICK_UP(3, "已取餐");

    private final Integer code;
    private final String value;

    OrderMakeStatusEnum(Integer code, String value) {
        this.code = code;
        this.value = value;
    }

    public static String get(Integer code) {
        return fromCode(code).value;
    }

    // 根据 code 获取枚举
    public static OrderMakeStatusEnum fromCode(int code) {
        for (OrderMakeStatusEnum status : values()) {
            if (status.code == code) {
                return status;
            }
        }
        throw new IllegalArgumentException("未知的订单状态 code：" + code);
    }
}
