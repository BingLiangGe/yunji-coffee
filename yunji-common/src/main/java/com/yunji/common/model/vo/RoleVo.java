package com.yunji.common.model.vo;

import com.yunji.common.model.domain.SysRoleDO;

/**
 * @Project: yunji-coffee
 * @Package com.yunji.system.vo
 * @FileName RoleVo.java
 * @Copyright Copyright © 2024 云集互联. All Rights Reserved
 * Company		com
 * @version 1.0
 * @since JDK 1.8.0_202
 * @CreateTime 2024-09-27 15:22:03
 * @Description 角色信息
 * @Modification Author                    History Time			Version				Description
 * --------------------------------------------------------------------------------
 * HuaAo0803@163.com	2024-09-27 15:22:03		1.0					1.0 Version
 */
public class RoleVo extends SysRoleDO {

    private static final long serialVersionUID = -2649638989646074050L;

    private Long userId;

    private String userName;

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }
}