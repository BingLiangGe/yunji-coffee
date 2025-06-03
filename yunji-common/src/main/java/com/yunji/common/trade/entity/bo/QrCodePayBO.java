package com.yunji.common.trade.entity.bo;

import lombok.Data;

@Data
public class QrCodePayBO {

    private String productName;
    private String tradeNo;
    private Integer amount;

}
