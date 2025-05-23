package com.yunji.aggregate.model.vo.analysis;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @Project: yunji-coffee
 * @Package: com.yunji.user.vo
 * @Title: AdminSaleTrend
 * <p>
 * History:
 * Date                     Version     Author          Summary
 * ============================================================
 * 2024-09-03 14:07:21      V1.0        HuaAo       新建类
 */
@Data
public class SaleTrendVO {

    @ApiModelProperty("日期")
    private String date;

    @ApiModelProperty("销售金额")
    private BigDecimal orderAmount;

    @ApiModelProperty("成本")
    private BigDecimal costPrice;

    @ApiModelProperty("毛利")
    private BigDecimal grossPrice;

    @ApiModelProperty("销售笔数")
    private Integer orderNums;
}