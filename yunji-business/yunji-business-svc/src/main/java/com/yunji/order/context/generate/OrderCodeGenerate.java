package com.yunji.order.context.generate;

import cn.hutool.core.date.DateUtil;
import com.yunji.common.constant.PrefixConstant;
import com.yunji.system.context.SystemUtil;

import java.util.concurrent.TimeUnit;

import static cn.hutool.core.date.DatePattern.PURE_DATE_PATTERN;

/**
 * @author : peter-zhu
 * @date : 2025/6/6 17:01
 * @description : TODO
 **/
public class OrderCodeGenerate {
    public static String generatePickUpCode(String prefix) {
        String currentTime = DateUtil.format(DateUtil.date(), PURE_DATE_PATTERN); // 格式：yyyyMMdd
        String key = PrefixConstant.ORDER_PICK_UP + prefix + currentTime;
        return prefix + SystemUtil.getIncrementKey(key, 1, TimeUnit.DAYS);
    }
}
