package com.yunji.common.trade.entity.request;

import lombok.Data;

import javax.servlet.http.HttpServletRequest;

@Data
public class ApiCallbackRequest  {

    private HttpServletRequest request;

}
