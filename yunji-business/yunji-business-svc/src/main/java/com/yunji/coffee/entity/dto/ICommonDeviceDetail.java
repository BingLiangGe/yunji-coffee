package com.yunji.coffee.entity.dto;



public interface ICommonDeviceDetail {
    Integer getOrdinal();  // 格子号
    Integer getDistance();  // 距离
    Integer getQuantityAvailable(); // 是否有货
    DeviceCellDetailDTO getCellDetail();
    Integer getMotorStatus();
}
