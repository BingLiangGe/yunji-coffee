package com.yunji.cabinet.task;

import com.yunji.cabinet.consumer.CabinetConsumer;
import com.yunji.cabinet.service.ICabinetCellService;
import com.yunji.cabinet.service.ICabinetService;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;

/**
 * @Project: yunji-coffee
 * @Package: com.yunji.cabinet.task
 * @Title: cabinetTask
 * <p>
 * History:
 * Date                     Version     Author          Summary
 * ============================================================
 * 2024-11-02 11:00:55      V1.0        HuaAo       新建类
 */
@Component("cabinetTask")
public class CabinetTask {

    @Resource
    ICabinetService cabinetService;

    @Resource
    CabinetConsumer cabinetConsumer;

    @Resource
    ICabinetCellService cabinetCellService;

    @Resource
    ICabinetCellService cellService;

    private static final String MESSAGE = "{}名下的货柜名称为{}的货柜,当前{}号格子已经超出三天时间未进行补货,请及时补货,谢谢!";

    @Transactional
    public void fillCargo() {

    }

}