package com.yunji.common.model.params;

import com.yunji.common.base.PageDTO;
import lombok.Data;

@Data
public class NoticeParams extends PageDTO {

    private Integer messageType;
    private String userType;
    private Long userId;

}
