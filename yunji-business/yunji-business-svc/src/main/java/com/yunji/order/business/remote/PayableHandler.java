package com.yunji.order.business.remote;

import com.yunji.order.bo.PayableBO;

import java.util.Map;

/**
 * @Project: yunji-coffee
 * @Package: com.yunji.order.remote
 * @Title: PayableHandler
 * @Description: 支付处理器
 * <p>
 * History:
 * Date						Version			Author			Summary
 * ========================================================================
 * 2024-04-22 20:08:25		V1.0			HuaAo		新建类
 */
public interface PayableHandler {
    Map<String, String> payoutTrade(PayableBO param) throws Exception;

    void searchPayout(String tradeCode) throws Exception;
}