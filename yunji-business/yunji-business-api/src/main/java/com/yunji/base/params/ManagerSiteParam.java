package com.yunji.base.params;

import com.yunji.base.domain.ManagerSiteDO;
import io.swagger.annotations.ApiModelProperty;

import java.util.List;

/**
 * @Project: yunji-coffee
 * @Package: com.yunji.user.params
 * @Title: ManagerSiteParam
 * @Description: TODO:
 * <p>
 * History:
 * Date                     Version     Author          Summary
 * ============================================================
 * 2024-07-04 11:28:34      V1.0        HuaAo       新建类
 */

public class ManagerSiteParam extends ManagerSiteDO {

    private static final long serialVersionUID = -5462163000881946605L;

    @ApiModelProperty("经理ID集合")
    private List<Long> managerIds;

    @ApiModelProperty("网点ID集合")
    private List<Long> siteIds;

    public List<Long> getManagerIds() {
        return managerIds;
    }

    public void setManagerIds(List<Long> managerIds) {
        this.managerIds = managerIds;
    }

    public List<Long> getSiteIds() {
        return siteIds;
    }

    public void setSiteIds(List<Long> siteIds) {
        this.siteIds = siteIds;
    }

    @Override
    public String toString() {
        return "ManagerSiteParam{" +
                "managerIds=" + managerIds +
                ", siteIds=" + siteIds +
                '}';
    }
}