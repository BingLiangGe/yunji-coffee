package com.yunji.web.common;

import com.alipay.api.AlipayApiException;
import com.yunji.common.base.response.Response;
import com.yunji.common.base.response.ResponseHelper;
import com.yunji.common.trade.entity.bo.QrCodePayBO;
import com.yunji.common.trade.entity.bo.RefundBO;
import com.yunji.common.trade.entity.bo.TransferBO;
import com.yunji.common.trade.enums.PayMode;
import com.yunji.common.trade.factory.TradePaymentsFactory;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.servlet.http.HttpServletRequest;

/**
 * @author : peter-zhu
 * @date : 2025/6/5 17:33
 * @description : TODO
 **/
@RestController
@Api(tags = "api测试相关")
@RequestMapping("/thirdParty/test")
public class ApiTestController {
    @ApiOperation("支付宝二维码付款")
    @PostMapping(value = "/aliQrcodeOrder")
    public Response<String> aliQrcodeOrder(@RequestBody QrCodePayBO bo) throws AlipayApiException {
        return ResponseHelper.success(TradePaymentsFactory.getStrategy(PayMode.ALIPAY.getCode()).qrcodePay(bo));
    }

    @ApiOperation("微信二维码付款")
    @PostMapping(value = "/wechatQrcodeOrder")
    public Response<String> wechatQrcodeOrder(@RequestBody QrCodePayBO bo) throws AlipayApiException {
        return ResponseHelper.success(TradePaymentsFactory.getStrategy(PayMode.WECHAT.getCode()).qrcodePay(bo));
    }

    @ApiOperation("支付宝转账")
    @PostMapping(value = "/aliTransfer")
    public Response<?> transfer(@RequestBody TransferBO bo) throws AlipayApiException {
        return ResponseHelper.success(TradePaymentsFactory.getStrategy(PayMode.ALIPAY.getCode()).transfer(bo));
    }

    @ApiOperation("微信转账")
    @PostMapping(value = "/wechatTransfer")
    public Response<?> wechatTransfer(@RequestBody TransferBO bo) throws AlipayApiException {
        return ResponseHelper.success(TradePaymentsFactory.getStrategy(PayMode.WECHAT.getCode()).transfer(bo));
    }

    @ApiOperation("支付宝退款")
    @PostMapping(value = "/aliRefund")
    public Response<?> aliRefund(@RequestBody RefundBO bo) throws AlipayApiException {
        return ResponseHelper.success(TradePaymentsFactory.getStrategy(PayMode.ALIPAY.getCode()).refund(bo));
    }

    @ApiOperation("微信退款")
    @PostMapping(value = "/wechatRefund")
    public Response<?> wechatRefund(@RequestBody RefundBO bo) throws AlipayApiException {
        return ResponseHelper.success(TradePaymentsFactory.getStrategy(PayMode.WECHAT.getCode()).refund(bo));
    }

    @ApiOperation("支付回调")
    @PostMapping("payCallback")
    public Response<?> payCallback(HttpServletRequest request) {

        return ResponseHelper.success();
    }
}
