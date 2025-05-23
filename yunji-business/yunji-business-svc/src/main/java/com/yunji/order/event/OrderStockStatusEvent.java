package com.yunji.order.event;

import lombok.Data;

@Data
public class OrderStockStatusEvent {

    private Long orderId;
    private String orderCode;
    private Integer storageStatus;

}
