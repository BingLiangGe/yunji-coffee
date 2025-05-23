package com.yunji.storage.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class StorageProductDTO {

    private Long productId;
    private BigDecimal allStock = BigDecimal.ZERO;
    private BigDecimal usableStock = BigDecimal.ZERO;
    private BigDecimal disableStock = BigDecimal.ZERO;
    private BigDecimal frozenStock = BigDecimal.ZERO;

}
