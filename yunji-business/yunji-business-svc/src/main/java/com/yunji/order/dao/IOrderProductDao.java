package com.yunji.order.dao;

import com.yunji.common.base.IBaseDao;
import com.yunji.order.domain.OrderProductDO;
import com.yunji.order.dto.OrderProductListParam;
import com.yunji.order.vo.OrderProductVO;

import java.util.List;

/**
 * @author : peter-zhu
 * @date : 2025/6/9 17:01
 * @description : TODO
 **/
public interface IOrderProductDao extends IBaseDao<OrderProductDO> {
    List<OrderProductVO> getList(OrderProductListParam param);

    boolean pickup(String pickupCode);
}
