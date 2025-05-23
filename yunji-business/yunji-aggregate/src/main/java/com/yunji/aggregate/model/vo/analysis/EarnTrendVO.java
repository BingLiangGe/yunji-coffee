package com.yunji.aggregate.model.vo.analysis;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @Project: yunji-coffee
 * @Package: com.yunji.user.vo
 * @Title: EarnTrendData
 * <p>
 * History:
 * Date                     Version     Author          Summary
 * ============================================================
 * 2024-09-03 16:53:50      V1.0        HuaAo       新建类
 */
@Data
public class EarnTrendVO {

    @ApiModelProperty("日期")
    private String date;

    @ApiModelProperty("收益")
    private BigDecimal earnAmount = BigDecimal.ZERO;

    @ApiModelProperty("收款金额")
    private BigDecimal orderAmount = BigDecimal.ZERO;
}