package com.yunji.common.utils;

import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import com.yunji.common.utils.spring.SpringUtils;

/**
 * 获取i18n资源文件
 * 
 * @author yunji
 */
public class MessageUtils
{
    private MessageUtils() {}

    /**
     * @Title	message
     * @Intro	根据消息键和参数 获取消息
     *          委托给spring messageSource
     * @Date    2024-06-09 12:27:45.616
     * @param	code 消息键
     * @param	args 参数
     * @return	String 获取国际化翻译值
     */
    public static String message(String code, Object... args)
    {
        MessageSource messageSource = SpringUtils.getBean(MessageSource.class);
        return messageSource.getMessage(code, args, LocaleContextHolder.getLocale());
    }
}
