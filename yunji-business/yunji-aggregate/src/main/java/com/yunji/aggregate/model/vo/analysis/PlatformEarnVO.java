package com.yunji.aggregate.model.vo.analysis;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.math.BigDecimal;

/**
 * @Project: yunji-coffee
 * @Package: com.yunji.user.vo
 * @Title: platformEarnData
 * <p>
 * History:
 * Date                     Version     Author          Summary
 * ============================================================
 * 2024-09-09 16:19:43      V1.0        HuaAo       新建类
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class PlatformEarnVO extends EarnTrendVO {

    @ApiModelProperty("分润比例")
    private BigDecimal ratio = BigDecimal.ZERO;
}