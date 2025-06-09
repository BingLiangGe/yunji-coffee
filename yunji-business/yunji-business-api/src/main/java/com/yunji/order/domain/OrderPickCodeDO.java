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
 * @date : 2025/6/9 17:01
 * @description : TODO
 **/
@EqualsAndHashCode(callSuper = true)
@Data
@TableName("t_order_pick_code")
public class OrderPickCodeDO extends BaseDO {
    @TableId(type = IdType.AUTO)
    @ApiModelProperty(value = "取餐码ID")
    private Long orderPickId;

    @ApiModelProperty(value = "订单明细ID")
    private Long orderDetailId;

    @ApiModelProperty("订单ID")
    private Long orderId;

    @ApiModelProperty("取餐码")
    private String pickCode;

    @ApiModelProperty("是否已取餐 0 未取  1 已取")
    private Integer pickStatus;
}
