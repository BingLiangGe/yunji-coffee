package com.yunji.order.business.delay;

import com.yunji.order.domain.OrderDO;

/**
 * @Project: yunji-coffee
 * @Package: com.yunji.order.business.pattern
 * @Title: BusinessHandler
 * @Description: 业务处理器
 * <p>
 * History:
 * Date						Version			Author			Summary
 * ========================================================================
 * 2024-04-20 16:40:50		V1.0			HuaAo		新建类
 */
public interface BusinessHandler {
    void process(OrderDO order);
}