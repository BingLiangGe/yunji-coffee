package com.yunji.web.common;

import com.yunji.common.base.response.Response;
import com.yunji.common.base.response.ResponseHelper;
import com.yunji.common.trade.entity.bo.QrCodePayBO;
import com.yunji.common.trade.entity.bo.RefundBO;
import com.yunji.common.trade.entity.bo.TransferBO;
import com.yunji.common.trade.enums.PayMode;
import com.yunji.common.trade.factory.ApiInterfaceFactory;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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
    public Response<String> aliQrcodeOrder(@RequestBody QrCodePayBO bo) {
        return ResponseHelper.success(ApiInterfaceFactory.getPaymentsStrategy(PayMode.ALIPAY.getCode()).generatePayQrCode(bo));
    }

    @ApiOperation("微信二维码付款")
    @PostMapping(value = "/wechatQrcodeOrder")
    public Response<String> wechatQrcodeOrder(@RequestBody QrCodePayBO bo) {
        return ResponseHelper.success(ApiInterfaceFactory.getPaymentsStrategy(PayMode.WECHAT.getCode()).generatePayQrCode(bo));
    }

    @ApiOperation("支付宝转账")
    @PostMapping(value = "/aliTransfer")
    public Response<?> transfer(@RequestBody TransferBO bo) {
        return ResponseHelper.success(ApiInterfaceFactory.getPaymentsStrategy(PayMode.ALIPAY.getCode()).transfer(bo));
    }

    @ApiOperation("微信转账")
    @PostMapping(value = "/wechatTransfer")
    public Response<?> wechatTransfer(@RequestBody TransferBO bo) {
        return ResponseHelper.success(ApiInterfaceFactory.getPaymentsStrategy(PayMode.WECHAT.getCode()).transfer(bo));
    }

    @ApiOperation("支付宝退款")
    @PostMapping(value = "/aliRefund")
    public Response<?> aliRefund(@RequestBody RefundBO bo) {
        return ResponseHelper.success(ApiInterfaceFactory.getPaymentsStrategy(PayMode.ALIPAY.getCode()).refund(bo));
    }

    @ApiOperation("微信退款")
    @PostMapping(value = "/wechatRefund")
    public Response<?> wechatRefund(@RequestBody RefundBO bo) {
        return ResponseHelper.success(ApiInterfaceFactory.getPaymentsStrategy(PayMode.WECHAT.getCode()).refund(bo));
    }

}
