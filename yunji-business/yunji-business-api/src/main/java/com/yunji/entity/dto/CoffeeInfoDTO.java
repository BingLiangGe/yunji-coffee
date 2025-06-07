package com.yunji.entity.dto;

import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
public class CoffeeInfoDTO extends DeviceInfoDTO implements ICommonDeviceInfo{
    private static final long serialVersionUID = 1L;

    private List<CoffeeDetailInfoDTO> infoList;

    @Override
    public List<ICommonDeviceDetail> getDetailList() {
        List<ICommonDeviceDetail> detailList = new ArrayList<>();
        for (CoffeeDetailInfoDTO infoDTO : infoList) {
            ICommonDeviceDetail deviceDetail = new ICommonDeviceDetail() {
                @Override
                public Integer getOrdinal() {
                    return infoDTO.getOrdinal();
                }

                @Override
                public Integer getDistance() {
                    return infoDTO.getDistance();
                }

                @Override
                public Integer getQuantityAvailable() {
                    return infoDTO.getTissueStatus();
                }

                @Override
                public Integer getMotorStatus() {
                    return infoDTO.getMotorStatus();
                }

                @Override
                public Integer getProductNums() {
                    return 0;
                }
            };
            detailList.add(deviceDetail);
        }
        return  detailList;
    }
}
