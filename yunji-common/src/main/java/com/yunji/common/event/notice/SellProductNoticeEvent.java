package com.yunji.common.event.notice;

import com.yunji.common.model.dto.LoginInfo;
import lombok.Data;

@Data
public class SellProductNoticeEvent extends NoticeEvent{

    private Long orderId;

    public SellProductNoticeEvent(LoginInfo loginInfo, Long orderId) {
        super(loginInfo);
        this.orderId = orderId;
    }
}
