package com.yunji.common.trade.entity.dto;

import lombok.Data;

@Data
public class PayDTO {
    private String appId;
    private String timestamp;
    private String nonceStr;
    private String prepayId;
    private String signType;
    private String paySign;
}
