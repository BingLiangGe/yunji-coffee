package com.yunji.order.dto;

import com.yunji.common.base.PageDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;

/**
 * @author ; peter-zhu
 * @date ; 2024/12/19 11;32
 * @description ; TODO
 **/
@EqualsAndHashCode(callSuper = true)
@Data
public class PayoutPageDTO extends PageDTO {
    private String createName;
    private String phone;
    private Integer applyStatus;
    private String payoutCode;
    private String payoutAccount;
    private BigDecimal minAmount;
    private BigDecimal maxAmount;
    private String channel;
}
