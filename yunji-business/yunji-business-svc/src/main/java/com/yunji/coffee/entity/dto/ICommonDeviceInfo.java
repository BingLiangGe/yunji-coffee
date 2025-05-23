package com.yunji.coffee.entity.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;

import java.util.Date;
import java.util.List;


public interface ICommonDeviceInfo {

     String getImei();
     Long getEventId();
     Integer getSleepStatus();
     Integer getLockStatus();
     Integer getBattleLevel();
     Integer getRssi(); //信号强度
     @JsonIgnore
     List<ICommonDeviceDetail> getDetailList();
     Date getLastTime();
}
