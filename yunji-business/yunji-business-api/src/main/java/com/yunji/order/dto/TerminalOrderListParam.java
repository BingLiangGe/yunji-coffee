package com.yunji.order.dto;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotBlank;
import java.util.List;

/**
 * @author : peter-zhu
 * @date : 2025/6/6 17:23
 * @description : TODO
 **/
@Data
public class TerminalOrderListParam {
    @ApiModelProperty(hidden = true)
    private List<Integer> orderStatusList;
    @ApiModelProperty("先暂时传二维码,以后肯定不止一个条件")
    @NotBlank(message = "货柜QRCode不能为空")
    private String qrCode;
}
