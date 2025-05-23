package com.yunji.order.command.retund;

import com.yunji.common.base.response.Response;

/**
 * @author : peter-zhu
 * @date : 2025/3/8 09:55
 * @description : TODO
 **/
public interface IRefundCommand<T,R> {
    R execute(T cmd);
}
