package com.yunji.order.emuns;

import com.yunji.common.utils.bean.BeanUtils;
import lombok.Getter;

import java.util.Objects;

/**
 * @author : peter-zhu
 * @date : 2025/6/5 16:25
 * @description : TODO
 **/
@Getter
public enum OrderSourceEnum {
    APP(1, "小程序", "A"),
    TERMINAL(2, "终端", "B");
    private final Integer code;
    private final String value;
    private final String pickupCodePrefix;

    OrderSourceEnum(Integer code, String value, String pickupCodePrefix) {
        this.code = code;
        this.value = value;
        this.pickupCodePrefix = pickupCodePrefix;
    }

    public static String getValue(Integer code) {
        return Objects.requireNonNull(get(code)).getValue();
    }

    public static OrderSourceEnum get(Integer code) {
        OrderSourceEnum[] enums = OrderSourceEnum.values();
        for (OrderSourceEnum e : enums) {
            if (Objects.equals(e.code, code)) {
                return e;
            }
        }
        return OrderSourceEnum.APP;
    }
}
