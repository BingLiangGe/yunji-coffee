package com.yunji.order.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.yunji.common.base.BaseDO;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * @author : peter-zhu
 * @date : 2025/5/26 18:10
 * @description : TODO
 **/
@TableName("t_order_product")
@EqualsAndHashCode(callSuper = true)
@Data
public class OrderProductDO extends BaseDO {
    @TableId(type = IdType.AUTO)
    private Long orderProductId;

    @ApiModelProperty("订单ID")
    private Long orderId;

    @ApiModelProperty(value = "订单流水号")
    private String orderCode;

    @ApiModelProperty(value = "订单明细ID")
    private Long orderDetailId;

    @ApiModelProperty(value = "商品sku")
    private String sku;

    @ApiModelProperty(value = "芯片IMEI")
    private String chipImei;

    @ApiModelProperty(value = "二维码Code")
    private String qrCode;

    @ApiModelProperty("取餐码")
    private String pickupCode;

    @ApiModelProperty("取餐状态 0 未取  1 已取")
    private Integer pickupStatus;

    @ApiModelProperty("制作状态 0 等待中  1 制作中  2已完成 3 已取餐")
    private Integer makeStatus;
}
