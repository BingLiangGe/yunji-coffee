package com.yunji.entity.dto;



public interface ICommonDeviceDetail {
    Integer getOrdinal();  // 格子号
    Integer getDistance();  // 距离
    Integer getQuantityAvailable(); // 是否有货
    Integer getMotorStatus();
    Integer getProductNums();
}
