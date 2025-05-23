package com.yunji.base.dto;

import io.swagger.annotations.ApiModel;
import io.swagger.annotations.ApiModelProperty;

import java.io.Serializable;

/**
 * @Project: yunji-coffee
 * @Package com.yunji.user.dto
 * @FileName StaffDTO.java
 * @Copyright Copyright © 2024 云集互联. All Rights Reserved
 * Company		com
 * @version 1.0
 * @since JDK 1.8.0_202
 * @CreateTime 2024-06-03 17:36:29
 * @Description 员工请求信息
 * @Modification Author                    History Time			Version				Description
 * --------------------------------------------------------------------------------
 * HuaAo0803@163.com	2024-06-03 17:36:29		1.0					1.0 Version
 */
@ApiModel(value = "员工请求信息", description = "员工请求信息")
public class StaffDTO implements Serializable {
    private static final long serialVersionUID = 1100083675642241066L;

    @ApiModelProperty("员工ID")
    private Long id;

    @ApiModelProperty(value = "员工电话", required = true)
    private String staffId;

    @ApiModelProperty(value = "员工昵称/真实姓名", required = true)
    private String staffName;

    @ApiModelProperty("员工性别 0-男 1-女")
    private Integer sex;

    @ApiModelProperty("员工年龄")
    private Integer age;

    @ApiModelProperty("站点ID")
    private Long siteId;

    @ApiModelProperty("站点名称")
    private String siteName;

    @ApiModelProperty("管理区域")
    private String manageRegion;

    public String getManageRegion() {
        return manageRegion;
    }

    public void setManageRegion(String manageRegion) {
        this.manageRegion = manageRegion;
    }

    public String getSiteName() {
        return siteName;
    }

    public void setSiteName(String siteName) {
        this.siteName = siteName;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getStaffId() {
        return staffId;
    }

    public void setStaffId(String staffId) {
        this.staffId = staffId;
    }

    public String getStaffName() {
        return staffName;
    }

    public void setStaffName(String staffName) {
        this.staffName = staffName;
    }

    public Integer getSex() {
        return sex;
    }

    public void setSex(Integer sex) {
        this.sex = sex;
    }

    public Integer getAge() {
        return age;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public Long getSiteId() {
        return siteId;
    }

    public void setSiteId(Long siteId) {
        this.siteId = siteId;
    }
}