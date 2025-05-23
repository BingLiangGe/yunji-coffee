package com.yunji.common.model.dto;

import lombok.Data;

/**
 * @author : peter-zhu
 * @date : 2024/12/31 09:25
 * @description : TODO
 **/
@Data
public class SysRoleDTO {
    private Long roleId;
    private String roleName;
    private String roleKey;
    private Integer roleSort;
    private Long belongId;
    private String dataScope;
}
