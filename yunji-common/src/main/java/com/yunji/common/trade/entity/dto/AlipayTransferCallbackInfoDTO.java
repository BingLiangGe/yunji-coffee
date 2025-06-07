package com.yunji.common.trade.entity.dto;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.io.Serializable;

@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class AlipayTransferCallbackInfoDTO implements Serializable {
    private static final long serialVersionUID = 1L;

    @JsonProperty("biz_scene")
    public String bizScene;
    @JsonProperty("action_type")
    public String actionType;
    @JsonProperty("out_biz_no")
    public String outBizNo;
    @JsonProperty("order_id")
    public String payFundOrderId;
    @JsonProperty("status")
    public String status;
    @JsonProperty("trans_amount")
    public String transAmount;

}
