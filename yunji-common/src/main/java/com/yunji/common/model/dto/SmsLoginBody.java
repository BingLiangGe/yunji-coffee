package com.yunji.common.model.dto;

import io.swagger.annotations.ApiModelProperty;

/**
 * @Project: yunji-coffee
 * @Package: com.yunji.common.core.domain.model
 * @Title: SmsLoginBody
 * <p>
 * History:
 * Date                     Version     Author          Summary
 * ============================================================
 * 2024-10-21 17:17:13      V1.0        HuaAo       新建类
 */

public class SmsLoginBody {

    /**
     * 手机号/邮箱
     */
    @ApiModelProperty("手机号/邮箱")
    private String number;

    /**
     * 验证码
     */
    @ApiModelProperty("验证码")
    private String code;

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }
}