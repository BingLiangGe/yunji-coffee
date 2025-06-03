package com.yunji.common.trade.enums;

import com.yunji.common.exception.ServiceException;
import com.yunji.common.utils.bean.BeanUtils;
import lombok.Getter;

import java.util.Objects;

/**
 * @Project: yunji-coffee
 * @Package: com.yunji.order.emuns
 * @Title: PayMode
 * @Description: 支付方式
 * <p>
 * History:
 * Date                     Version     Author          Summary
 * ============================================================
 * 2024-04-10 20:03:06      V1.0        HuaAo       新建类
 */

@Getter
public enum PayMode {
    NOT_EXISTS(-1, "无",""),
    PURSE(0, "余额支付",""),
    WECHAT(1, "微信支付","WechatPaymentService"),
    ALIPAY(2, "阿里支付","AlipayPaymentService");
    private final Integer code;
    private final String text;
    private final String service;

    PayMode(Integer code, String text,String service) {
        this.code = code;
        this.text = text;
        this.service = service;
    }

    public static PayMode get(Integer code) {
        if (BeanUtils.isNull(code)) {
            return null;
        }
        PayMode[] enums = PayMode.values();
        for (PayMode e : enums) {
            if (Objects.equals(e.code, code)) {
                return e;
            }
        }
        throw new ServiceException("");
    }

    public static String getService(Integer code) {
        return Objects.requireNonNull(get(code)).getService();
    }

    public static String getText(Integer code) {
        return Objects.requireNonNull(get(code)).getText();
    }
}
