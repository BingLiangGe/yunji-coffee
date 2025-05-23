package com.yunji.aggregate.model.dto.analysis;

import com.yunji.common.base.BaseDTO;
import io.swagger.annotations.ApiModelProperty;

import java.time.LocalDate;

;

/**
 * @Project: yunji-coffee
 * @Package: com.yunji.user.dto
 * @Title: StatsDTO
 * <p>
 * History:
 * Date                     Version     Author          Summary
 * ============================================================
 * 2024-09-09 10:24:35      V1.0        HuaAo       新建类
 */

public class StatsDTO extends BaseDTO {

    private static final long serialVersionUID = -624289148430306275L;

    @ApiModelProperty("开始时间")
    private LocalDate beginDay;

    @ApiModelProperty("结束时间")
    private LocalDate closeDay;

    @ApiModelProperty("统计类型 0-按天统计 1-按月统计 2-按年统计")
    private Integer statsType;

    public LocalDate getBeginDay() {
        return beginDay;
    }

    public void setBeginDay(LocalDate beginDay) {
        this.beginDay = beginDay;
    }

    public LocalDate getCloseDay() {
        return closeDay;
    }

    public void setCloseDay(LocalDate closeDay) {
        this.closeDay = closeDay;
    }

    public Integer getStatsType() {
        return statsType;
    }

    public void setStatsType(Integer statsType) {
        this.statsType = statsType;
    }
}