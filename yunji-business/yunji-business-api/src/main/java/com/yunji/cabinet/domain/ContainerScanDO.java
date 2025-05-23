package com.yunji.cabinet.domain;

import com.baomidou.mybatisplus.annotation.TableId;
import com.baomidou.mybatisplus.annotation.TableName;
import com.yunji.common.base.BaseDO;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

/**
 * @author : peter-zhu
 * @date : 2024/12/23 19:07
 * @description : TODO
 **/
@EqualsAndHashCode(callSuper = true)
@TableName("tl_ct_container_scan")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ContainerScanDO extends BaseDO {
    @TableId
    private String scanCode;
    private Long scanUserId;
    private String scanPhone;
    private String scanUserName;
    private Long containerId;
    private Integer orderTimes;
    private Integer queryProductTimes;
}
