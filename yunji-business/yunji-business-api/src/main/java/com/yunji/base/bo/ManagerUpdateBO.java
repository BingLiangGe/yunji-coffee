package com.yunji.base.bo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ManagerUpdateBO {

    private Long managerId;
    private BigDecimal scale;
    private Integer scaleType;
    private Integer customPrice;

}
