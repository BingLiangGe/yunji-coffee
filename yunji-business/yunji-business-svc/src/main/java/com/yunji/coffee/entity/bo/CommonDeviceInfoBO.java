package com.yunji.coffee.entity.bo;

import com.yunji.coffee.entity.dto.ICommonDeviceInfo;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * @author : peter-zhu
 * @date : 2025/2/8 13:50
 * @description : TODO
 **/
@AllArgsConstructor
@NoArgsConstructor
@Data
public class CommonDeviceInfoBO {
    private ICommonDeviceInfo beforeDeviceInfo;
    private ICommonDeviceInfo afterDeviceInfo;
}
