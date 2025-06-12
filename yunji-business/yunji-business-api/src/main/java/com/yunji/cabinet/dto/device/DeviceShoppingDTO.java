package com.yunji.cabinet.dto.device;

import lombok.Data;

@Data
public class DeviceShoppingDTO {
    private String sku;
    private String pickupCode;

    public DeviceShoppingDTO(String sku, String pickupCode) {
        this.sku = sku;
        this.pickupCode = pickupCode;
    }
}
