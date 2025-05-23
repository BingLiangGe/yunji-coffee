package com.yunji.aggregate.model.vo.analysis;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @Project: yunji-coffee
 * @Package: com.yunji.user.vo
 * @Title: HomeCurrentDate
 * <p>
 * History:
 * Date                     Version     Author          Summary
 * ============================================================
 * 2024-09-02 16:58:35      V1.0        HuaAo       首页当日数据
 */
@Data
public class HomeCurrentVO {

    @ApiModelProperty("今日销售总额")
    private BigDecimal orderAmount;

    @ApiModelProperty("今日销售笔数")
    private Integer orderNums;

    @ApiModelProperty("今日销售收益")
    private BigDecimal orderEarns;

    @ApiModelProperty("今日售后笔数")
    private Integer orderRefund;
}