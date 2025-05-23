package com.yunji.cabinet.dao;

import com.yunji.cabinet.bo.BindCodeRemoteBO;
import com.yunji.cabinet.bo.BindCodeSelectQueryBO;
import com.yunji.cabinet.domain.DeviceBindDO;
import com.yunji.common.base.IBaseDao;

public interface IBindCodeDao extends IBaseDao<DeviceBindDO> {
    boolean delete(BindCodeRemoteBO bo);

    DeviceBindDO select(BindCodeSelectQueryBO bo);

    boolean removeByImeiOrQrCode(BindCodeRemoteBO bindCodeRemoteBO);
}
