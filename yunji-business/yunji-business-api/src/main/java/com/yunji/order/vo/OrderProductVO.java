package com.yunji.order.vo;

import com.yunji.order.emuns.OrderMakeStatusEnum;
import com.yunji.order.emuns.OrderStatusEnum;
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
public class OrderProductVO {
    @ApiModelProperty("订单取餐号")
    private String pickupNo;
    @ApiModelProperty("商品ID")
    private Long productId;
    @ApiModelProperty("商品名称")
    private String productName;
    @ApiModelProperty("sku")
    private String sku;
    @ApiModelProperty("配方参数")
    private List<ProductOptionAttrDO> optionAttrs;
    @ApiModelProperty("订单头状态")
    private Integer orderStatus;
    @ApiModelProperty("订单头状态描述")
    private String orderStatusDesc;
    @ApiModelProperty("商品取餐码")
    private String pickupCode;
    @ApiModelProperty("取餐状态 0 未取  1 已取")
    private Integer pickupStatus;
    @ApiModelProperty("订单商品制作状态")
    private Integer makeStatus;
    @ApiModelProperty("订单商品制作状态描述")
    private String makeStatusDesc;

    public String getOrderStatusDesc() {
        return OrderStatusEnum.get(getOrderStatus());
    }
    public String getMakeStatusDesc() {
        return OrderMakeStatusEnum.get(getMakeStatus());
    }
}
