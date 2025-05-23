package com.yunji.aggregate.model.dto.analysis;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

@Data
public class LocationSalesStatsParam extends StatisticsCommonParam {

    @ApiModelProperty("代理商ID")
    private Long agentId;
    @ApiModelProperty("代理商名称")
    private String agentName;
    @ApiModelProperty("网点ID")
    private Long siteId;
    @ApiModelProperty("网点名称")
    private String siteName;
    @ApiModelProperty("点位ID")
    private Long locationId;
    @ApiModelProperty("点位名称")
    private String locationName;
    @ApiModelProperty("点位类型ID")
    private Long locationTypeId;
    @ApiModelProperty("点位类型名称")
    private String locationTypeName;

    @ApiModelProperty("网点Id集合")
    private List<Long> siteIds;
}
