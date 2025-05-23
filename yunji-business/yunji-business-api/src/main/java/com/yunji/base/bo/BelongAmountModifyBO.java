package com.yunji.base.bo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author : peter-zhu
 * @date : 2024/12/16 13:55
 * @description : TODO
 **/
@Data
@Builder
public class BelongAmountModifyBO {

    private Long belongId;

    @ApiModelProperty(value = "账户余额")
    private BigDecimal remainAmount;

    @ApiModelProperty(value = "冻结金额")
    private BigDecimal frozenAmount;

    @ApiModelProperty(value = "提现收益")
    private BigDecimal cashAmount;

    @ApiModelProperty(value = "累计收益")
    private BigDecimal earnAmount;

    @ApiModelProperty(value = "退款金额")
    private BigDecimal refundAmount;
}
