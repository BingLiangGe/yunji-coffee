package com.yunji.web.common;

import com.yunji.base.business.MemberBusiness;
import com.yunji.base.business.UserLoginBusiness;
import com.yunji.common.base.response.Response;
import com.yunji.common.base.response.ResponseHelper;
import com.yunji.common.trade.entity.request.ApiCallbackRequest;
import com.yunji.common.trade.enums.PayMode;
import com.yunji.common.trade.factory.ApiInterfaceFactory;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;
import java.util.List;


@Api(tags = "第三方回调")
@Slf4j
@RestController
@RequestMapping("/callback")
public class ApiCallbackController {

    @Resource
    private UserLoginBusiness loginBusiness;

    @ApiOperation("支付宝支付回调/包含退款")
    @PostMapping("/alipay/pay")
    public Response<?> alipayPayCallback(HttpServletRequest request) {
        return ResponseHelper.success(ApiInterfaceFactory.getPaymentsStrategy(PayMode.ALIPAY.getCode()).payCallback(new ApiCallbackRequest(request)));
    }

    @ApiOperation("支付宝转账回调")
    @PostMapping("/alipay/transfer")
    public Response<?> alipayTransferCallback(HttpServletRequest request) {
        return ResponseHelper.success(ApiInterfaceFactory.getPaymentsStrategy(PayMode.ALIPAY.getCode()).transferCallback(new ApiCallbackRequest(request)));
    }

    @ApiOperation("微信支付回调")
    @PostMapping("/wechat/pay")
    public Response<?> wechatPayCallback(HttpServletRequest request) {
        return ResponseHelper.success(ApiInterfaceFactory.getPaymentsStrategy(PayMode.WECHAT.getCode()).payCallback(new ApiCallbackRequest(request)));
    }

    @ApiOperation("支付宝转账回调")
    @PostMapping("/wechat/transfer")
    public Response<?> wechatTransferCallback(HttpServletRequest request) {
        return ResponseHelper.success(ApiInterfaceFactory.getPaymentsStrategy(PayMode.WECHAT.getCode()).transferCallback(new ApiCallbackRequest(request)));
    }

    @ApiOperation("支付宝退款回调")
    @PostMapping("/wechat/refund")
    public Response<?> wechatRefundCallback(HttpServletRequest request) {
        return ResponseHelper.success(ApiInterfaceFactory.getPaymentsStrategy(PayMode.WECHAT.getCode()).refundCallback(new ApiCallbackRequest(request)));
    }

    @ApiOperation("微信网页扫码登录获取Code回调")
    @GetMapping("/wechat/qrcodeLogin")
    public Response<?> wechatQrcodeLoginCallback(@RequestParam("code") String code,@RequestParam("state") String state) {
        return ResponseHelper.success(loginBusiness.qrcodeLogin(code,state));
    }

}
