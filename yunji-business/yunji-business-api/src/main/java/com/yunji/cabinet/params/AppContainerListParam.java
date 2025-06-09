package com.yunji.cabinet.params;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

import javax.validation.constraints.NotNull;

/**
 * @author : peter-zhu
 * @date : 2025/6/7 15:59
 * @description : TODO
 **/
@Data
public class AppContainerListParam {
    @ApiModelProperty("经度")
    @NotNull(message = "经度不能为空")
    private Double longitude;
    @ApiModelProperty("维度")
    @NotNull(message = "维度不能为空")
    private Double latitude;
}
