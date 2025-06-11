package com.yunji.coupon.vo;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @author : peter-zhu
 * @date : 2025/6/7 15:28
 * @description : TODO
 **/
@Data
public class AppContainerVO {
    @ApiModelProperty("货柜Id")
    private Long containerId;
    @ApiModelProperty("货柜二维码")
    private String qrcode;
    @ApiModelProperty("货柜名称")
    private String containerName;
    @ApiModelProperty("货柜地址")
    private String containerAddress;
    @ApiModelProperty("距离米")
    private int distance;
    @ApiModelProperty("经度")
    private double longitude;
    @ApiModelProperty("维度")
    private double latitude;

    public AppContainerVO(int distance, double latitude, double longitude) {
        this.distance = distance;
        this.latitude = latitude;
        this.longitude = longitude;
    }
}
