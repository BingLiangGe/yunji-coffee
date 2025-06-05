package com.yunji.order.vo;

import lombok.Data;

/**
 * @author : peter-zhu
 * @date : 2025/6/5 17:08
 * @description : TODO
 **/
@Data
public class CreateOrderVO {
    private Long orderId;
    private String orderCode;
    private String alipayQrcode;
    private String wechatQrcode;

    public CreateOrderVO() {
    }

    public CreateOrderVO(Long orderId, String orderCode) {
        this.orderCode = orderCode;
        this.orderId = orderId;
    }
}
