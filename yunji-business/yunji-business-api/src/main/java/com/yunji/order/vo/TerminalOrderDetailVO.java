package com.yunji.order.vo;

import com.yunji.product.domain.ProductOptionAttrDO;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

/**
 * @author : peter-zhu
 * @date : 2025/6/6 17:45
 * @description : TODO
 **/
@Data
public class TerminalOrderDetailVO {
    @ApiModelProperty("取餐号")
    private String pickupCode;

    @ApiModelProperty("配方参数")
    private List<ProductOptionAttrDO> optionAttrs;
//    @ApiModelProperty("配方参数md5")
//    private String optionAttrsMd5;

    @ApiModelProperty("订单头状态")
    private Integer  orderStatus;
    @ApiModelProperty("订单头状态描述")
    private String  orderStatusDesc;
    @ApiModelProperty("订单明细状态")
    private Integer  detailStatus;
    @ApiModelProperty("订单明细状态描述")
    private String  detailStatusDesc;

    public TerminalOrderDetailVO(String pickupCode) {
        this.pickupCode = pickupCode;
    }
}
