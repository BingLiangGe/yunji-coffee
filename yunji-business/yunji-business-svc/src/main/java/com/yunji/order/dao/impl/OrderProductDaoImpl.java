package com.yunji.order.dao.impl;

import com.github.yulichang.wrapper.MPJLambdaWrapper;
import com.yunji.common.base.BaseDaoImpl;
import com.yunji.order.dao.IOrderProductDao;
import com.yunji.order.domain.OrderDO;
import com.yunji.order.domain.OrderDetailDO;
import com.yunji.order.domain.OrderProductDO;
import com.yunji.order.dto.OrderProductListParam;
import com.yunji.order.emuns.OrderMakeStatusEnum;
import com.yunji.order.mapper.IOrderProductMapper;
import com.yunji.order.vo.OrderProductVO;
import org.springframework.stereotype.Repository;
import org.springframework.util.CollectionUtils;
import org.springframework.util.StringUtils;

import java.util.List;

/**
 * @author : peter-zhu
 * @date : 2025/6/9 17:00
 * @description : TODO
 **/
@Repository
public class OrderProductDaoImpl extends BaseDaoImpl<IOrderProductMapper, OrderProductDO> implements IOrderProductDao {
    @Override
    public List<OrderProductVO> getList(OrderProductListParam param) {
        MPJLambdaWrapper<OrderProductDO> wrapper = new MPJLambdaWrapper<>();
        wrapper.selectAll(OrderProductDO.class).select(OrderDO::getPickupNo, OrderDO::getOrderStatus)
                .select(OrderDetailDO::getProductId, OrderDetailDO::getSku, OrderDetailDO::getProductName,
                        OrderDetailDO::getOptionAttrs)
                .innerJoin(OrderDetailDO.class, OrderDetailDO::getOrderDetailId, OrderProductDO::getOrderDetailId)
                .innerJoin(OrderDO.class, OrderDO::getOrderId, OrderProductDO::getOrderId)
                .eq(param.getOrderId() != null, OrderProductDO::getOrderId, param.getOrderId())
                .eq(param.getDetailId() != null, OrderProductDO::getOrderDetailId, param.getDetailId())
                .eq(StringUtils.hasText(param.getQrCode()), OrderProductDO::getQrCode, param.getQrCode())
                .in(!CollectionUtils.isEmpty(param.getOrderStatusList()), OrderDO::getOrderStatus, param.getOrderStatusList())
                .orderByDesc(OrderDetailDO::getCreateTime);
        return selectJoinList(OrderProductVO.class, wrapper);
    }

    @Override
    public boolean pickup(String pickupCode) {
        return lambdaUpdate().set(OrderProductDO::getMakeStatus, OrderMakeStatusEnum.PICK_UP.getCode())
                .eq(OrderProductDO::getPickupCode, pickupCode).update();
    }
}
