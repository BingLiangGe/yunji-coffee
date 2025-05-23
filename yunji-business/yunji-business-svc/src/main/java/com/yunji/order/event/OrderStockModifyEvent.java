package com.yunji.order.event;

import com.yunji.order.domain.OrderDO;
import com.yunji.order.dto.OrderDetailDTO;
import lombok.Data;

import java.util.List;

/**
 * @author : peter-zhu
 * @date : 2025/3/18 15:20
 * @description : TODO
 **/
@Data
public class OrderStockModifyEvent {
    private OrderDO orderDO;

    private List<OrderDetailDTO> detailList;
}
