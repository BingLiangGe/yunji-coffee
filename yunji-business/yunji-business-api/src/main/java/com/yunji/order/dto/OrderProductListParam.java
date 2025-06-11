package com.yunji.order.dto;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import java.util.List;

/**
 * @author : peter-zhu
 * @date : 2025/6/6 17:23
 * @description : TODO
 **/
@Data
public class OrderProductListParam {
    @ApiModelProperty(hidden = true)
    private List<Integer> orderStatusList;
    @ApiModelProperty("先暂时传二维码,以后肯定不止一个条件")
    private String qrCode;
    @ApiModelProperty(hidden = true)
    private Long orderId;
    @ApiModelProperty(hidden = true)
    private Long detailId;
}
