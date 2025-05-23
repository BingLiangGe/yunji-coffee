package com.yunji.order.event;

import com.yunji.order.domain.OrderDO;
import com.yunji.order.dto.OrderDetailDTO;
import lombok.Data;

import java.util.List;

@Data
public class OrderStockCreateEvent {
    private OrderDO orderDO;

    List<OrderDetailDTO> detailList;
}
