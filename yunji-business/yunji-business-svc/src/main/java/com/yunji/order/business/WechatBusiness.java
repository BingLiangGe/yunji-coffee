package com.yunji.order.business;

import com.yunji.order.business.remote.WechatDelivered;
import com.yunji.order.domain.OrderDO;
import com.yunji.order.service.RequestService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import javax.annotation.Resource;
import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;


/**
 * @Project: yunji-coffee
 * @Package: com.yunji.order.business
 * @Title: WechatBusiness
 * @Description: 微信业务处理
 * <p>
 * History:
 * Date                     Version     Author          Summary
 * ============================================================
 * 2024-04-11 18:09:27      V1.0        HuaAo       新建类
 */
@Slf4j
@Component
public class WechatBusiness {
    @Resource
    WechatDelivered wechatDelivered;

    public static Long multiply100(BigDecimal amt){
        return amt.multiply(new BigDecimal("100")).longValue();
    }

    public void wechatLogistics(OrderDO order) {
        wechatDelivered.wechatLogistics(order);
    }


}

