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
    APP(1, "小程序"),
    TERMINAL(2, "终端");
    private final Integer code;
    private final String value;
    OrderSourceEnum(Integer code, String value) {
        this.code = code;
        this.value = value;
    }
    public static String get(Integer code) {
        if (BeanUtils.isNull(code)) {
            return null;
        }
        OrderSourceEnum[] enums = OrderSourceEnum.values();
        for (OrderSourceEnum e : enums) {
            if (Objects.equals(e.code, code)) {
                return e.value;
            }
        }
        return null;
    }
}
