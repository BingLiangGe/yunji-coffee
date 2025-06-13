package com.yunji.order.vo;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.google.common.collect.Lists;
import com.google.common.collect.Maps;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

/**
 * @author : peter-zhu
 * @date : 2025/6/11 17:32
 * @description : TODO
 **/
@Data
public class AppMainPageOrderVO {
    @ApiModelProperty("优惠券数量")
    private int couponCount;
    @ApiModelProperty("订单数量")
    private int orderCount;
    @ApiModelProperty("未完成订单数量")
    private int pendingOrderCount;
    @ApiModelProperty(hidden = true)
    @JsonIgnore
    private transient List<OrderVO> orderVOList;
    @ApiModelProperty("未完成订单 商品名称 取餐码 状态")
    private List<Map<String, Object>> orderList;

    public List<Map<String, Object>> getOrderList() {
        List<Map<String, Object>> list = Lists.newArrayList();
        for (OrderVO orderVO : orderVOList) {
            Map<String, Object> map = Maps.newHashMap();
            map.put("pickupNo", orderVO.getPickupNo());
            map.put("orderStatusDesc", orderVO.getOrderStatusDesc());
            map.put("detailList", orderVO.getDetailList().stream()
                    .map(item -> item.getProductNums() + " 杯-" + item.getProductName())
                    .collect(Collectors.joining(",")));
            list.add(map);
        }
        return list;
    }
}
