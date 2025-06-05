package com.yunji.common.trade.entity.bo;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class QrCodePayBO {
    private String productName;
    private String tradeNo;
    private BigDecimal amount;
    public QrCodePayBO(BigDecimal amount, String productName, String tradeNo) {
        this.amount = amount;
        this.productName = productName;
        this.tradeNo = tradeNo;
    }
}
