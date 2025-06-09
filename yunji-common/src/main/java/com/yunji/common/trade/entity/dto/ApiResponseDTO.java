package com.yunji.common.trade.entity.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ApiResponseDTO {

    private boolean success;
    private String tradeNo;
    private String apiCode;
    private String apiTime;
    private String message;

}
