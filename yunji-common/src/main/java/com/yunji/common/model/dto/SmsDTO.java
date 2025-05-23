package com.yunji.common.model.dto;

import io.swagger.annotations.ApiModelProperty;
import lombok.Data;

/**
 * @Project: yunji-coffee
 * @Package: com.yunji.common.sms.dto
 * @Title: SmsDTO
 * <p>
 * History:
 * Date                     Version     Author          Summary
 * ============================================================
 * 2024-10-11 16:20:23      V1.0        HuaAo       新建类
 */
@Data
public class SmsDTO {

    @ApiModelProperty(value = "邮箱/手机号", required = true)
    private String number;

    @ApiModelProperty("号码类型 0-手机号 1-邮箱")
    private Integer type;

}