package com.yunji.common.trade.entity.bo;

import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RefundBO {

    @ApiModelProperty("交易单号")
    private String tradeNo;
    @ApiModelProperty("退款单号")
    private String refundNo;
    @ApiModelProperty("交易总金额")
    private Integer amount;
    @ApiModelProperty("退款金额")
    private Integer refundAmount;
    @ApiModelProperty("退款备注")
    private String refundRemark;

}
