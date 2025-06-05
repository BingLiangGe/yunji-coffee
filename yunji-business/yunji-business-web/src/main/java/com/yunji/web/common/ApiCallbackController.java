package com.yunji.web.common;

import com.yunji.common.base.response.Response;
import com.yunji.common.base.response.ResponseHelper;
import com.yunji.common.trade.entity.request.ApiCallbackRequest;
import com.yunji.common.trade.enums.PayMode;
import com.yunji.common.trade.factory.TradePaymentsFactory;
import com.yunji.common.utils.JsonUtil;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@Api(tags = "第三方回调")
@Slf4j
@RestController
@RequestMapping("/callback")
public class ApiCallbackController {

    @ApiOperation("支付宝支付回调")
    @PostMapping("/alipay/pay")
    public Response<?> payCallback(@RequestBody ApiCallbackRequest request) {
        log.info("ApiCallbackRequest payCallback:{}", JsonUtil.toJsonString(request));
        return ResponseHelper.success(TradePaymentsFactory.getStrategy(PayMode.ALIPAY.getCode()).payCallback(request));
    }

    @ApiOperation("支付宝转账回调")
    @PostMapping("/alipay/transfer")
    public Response<?> transferCallback(@RequestBody ApiCallbackRequest request) {
        log.info("ApiCallbackRequest transferCallback:{}", JsonUtil.toJsonString(request));
        return ResponseHelper.success(TradePaymentsFactory.getStrategy(PayMode.ALIPAY.getCode()).transferCallback(request));
    }

    @ApiOperation("支付宝退款回调")
    @PostMapping("/alipay/refund")
    public Response<?> refundCallback(@RequestBody ApiCallbackRequest request) {
        log.info("ApiCallbackRequest refundCallback:{}", JsonUtil.toJsonString(request));
        return ResponseHelper.success(TradePaymentsFactory.getStrategy(PayMode.ALIPAY.getCode()).refundCallback(request));
    }

}
