package com.yunji.base.dto;

import io.swagger.annotations.ApiModelProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class QrcodeLoginDTO {
    @ApiModelProperty("是否有手机号 0-否 1-是")
    private Integer status;
    @ApiModelProperty("用户ID")
    private Long memberId;
    @ApiModelProperty("手机号")
    private List<String> phoneList;
}
