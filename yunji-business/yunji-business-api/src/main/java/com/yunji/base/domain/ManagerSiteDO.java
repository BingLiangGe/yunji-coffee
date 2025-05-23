package com.yunji.base.domain;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.yunji.common.annotation.Excel;
;
import com.yunji.common.base.BaseDO;
import io.swagger.annotations.ApiModelProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

import java.io.Serializable;

/**
 * @Project: yunji-coffee
 * @Package com.yunji.user.domain
 * @FileName MangerSite.java
 * @Copyright Copyright © 2024 云集互联. All Rights Reserved
 * Company		com
 * @version 1.0
 * @since JDK 1.8.0_202
 * @CreateTime 2024-05-30 10:23:10
 * @Description 用户与网点绑定关系
 * @Modification Author                    History Time			Version				Description
 * --------------------------------------------------------------------------------
 * HuaAo0803@163.com	2024-05-30 10:23:10		1.0					1.0 Version
 */
@EqualsAndHashCode(callSuper = true)
@Data
@TableName("t_manager_site")
public class ManagerSiteDO extends BaseDO implements Serializable {
    private static final long serialVersionUID = 2343396077272092353L;

    @TableId(type = IdType.AUTO)
    @Excel(name = "主键ID")
    @ApiModelProperty("主键ID")
    private Long id;

    @Excel(name = "站点用户ID")
    @ApiModelProperty("站点用户ID")
    private Long managerId;

    @Excel(name = "网点ID")
    @ApiModelProperty("网点ID")
    private Long siteId;
}