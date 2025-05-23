package com.yunji.coffee.entity.dto;

import lombok.Data;

import java.io.Serializable;
import java.util.Date;

@Data
public abstract class DeviceInfoDTO implements Serializable, ICommonDeviceInfo {
    private static final long serialVersionUID = 1L;
    private String imei;
    private Long eventId;
    private Integer sleepStatus;
    private Integer lockStatus;
    private Integer battleLevel;
    private Integer rssi; //信号强度
    private Date lastTime;
}
