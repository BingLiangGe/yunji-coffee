package com.yunji.common.trade.factory;

import com.yunji.common.trade.enums.PayMode;
import com.yunji.common.trade.service.IPaymentEngine;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class TradePaymentsFactory {

    public static final String ALIPAY = "AlipayPaymentService";
    public static final String WECHAT = "WechatPaymentService";

    private static Map<String, IPaymentEngine> strategyMap;

    @Autowired
    protected  void setDeviceEngine(Map<String, IPaymentEngine>  strategyMap) {
        TradePaymentsFactory.strategyMap = strategyMap;
    }

    public static IPaymentEngine getStrategy(Integer typeCode) {
        return strategyMap.get(PayMode.getService(typeCode));
    }

}
