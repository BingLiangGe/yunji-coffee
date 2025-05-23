package com.yunji.base.dto;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import java.util.List;

@Data
public class DeployStaffDTO {

    @ApiModelProperty(value = "点位ID",required = true)
    private Long locationId;

    @ApiModelProperty(value = "员工Ids")
    private List<Long> staffIds;


}
