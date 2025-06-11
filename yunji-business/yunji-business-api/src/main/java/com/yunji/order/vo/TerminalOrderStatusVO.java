package com.yunji.order.vo;

import com.yunji.common.annotation.Excel;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author : peter-zhu
 * @date : 2025/6/10 15:02
 * @description : TODO
 **/
@Data
public class TerminalOrderStatusVO {
    private Long orderId;
    @ApiModelProperty("订单号")
    private String orderCode;
    @ApiModelProperty("订单状态")
    private Integer orderStatus;
    @ApiModelProperty("订单状态描述")
    private String orderStatusDesc;
    @ApiModelProperty("取餐号")
    private String pickupNo;
    @ApiModelProperty("支付金额")
    private BigDecimal actualAmount;

    public TerminalOrderStatusVO() {
    }

    public TerminalOrderStatusVO(BigDecimal actualAmount, String orderCode, Long orderId, Integer orderStatus, String orderStatusDesc, String pickupNo) {
        this.actualAmount = actualAmount;
        this.orderCode = orderCode;
        this.orderId = orderId;
        this.orderStatus = orderStatus;
        this.orderStatusDesc = orderStatusDesc;
        this.pickupNo = pickupNo;
    }
}
