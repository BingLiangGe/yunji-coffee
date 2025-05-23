package com.yunji.base.domain;

import io.swagger.annotations.ApiModelProperty;

import java.io.Serializable;

/**
 * @Package com.yunji.user.domain
 * FileName:	LoginStaff.java
 * Copyright:	Copyright © 2024 云集互联 All Rights Reserved
 * Company:		云集互联
 * @version: 1.0
 * @since: JDK 1.8.0_202
 * Create at:   2024-04-07 01:35:08
 * Description:
 * 员工登录参数
 * Modification History:
 * Author					Date					Version         Description
 * -------------------------------------------------------------------------------------
 * HuaAo0803@163.com	2024-04-07 01:35:08     1.0             1.0 Version
 */
public class LoginStaffDO implements Serializable {
    private static final long serialVersionUID = -4209459748343929175L;

    @ApiModelProperty("员工账号")
    private String staffId;

    @ApiModelProperty("员工密码")
    private String staffPwd;

    public String getStaffId() {
        return staffId;
    }

    public void setStaffId(String staffId) {
        this.staffId = staffId;
    }

    public String getStaffPwd() {
        return staffPwd;
    }

    public void setStaffPwd(String staffPwd) {
        this.staffPwd = staffPwd;
    }
}
