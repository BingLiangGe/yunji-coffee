package com.yunji.cabinet.service;

import com.yunji.cabinet.domain.TakeDeliveryDO;
import com.yunji.cabinet.params.RecordParam;
import com.yunji.cabinet.vo.TakeDeliveryVO;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface ITakeDeliveryService{
    void create(TakeDeliveryDO takeDeliveryDO);

    List<TakeDeliveryVO> searchPageList(RecordParam param);
}
