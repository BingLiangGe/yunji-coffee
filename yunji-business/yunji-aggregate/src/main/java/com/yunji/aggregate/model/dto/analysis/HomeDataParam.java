package com.yunji.aggregate.model.dto.analysis;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @Project: yunji-coffee
 * @Package: com.yunji.user.params
 * @Title: StorageDataParam
 * <p>
 * History:
 * Date                     Version     Author          Summary
 * ============================================================
 * 2024-09-03 09:12:39      V1.0        HuaAo       首页查询参数
 */
@Data
public class HomeDataParam {
    @ApiModelProperty("所属ID")
    private Long belongId;

    @ApiModelProperty("父级ID")
    private Long parentId;

    @ApiModelProperty("退款类型")
    private Integer refundType;

    @ApiModelProperty("统计类型 1-近七天 2-本月 3-上月 4-近半年")
    private Integer trendType;

    @ApiModelProperty("收益类型")
    private Integer earnType;
}