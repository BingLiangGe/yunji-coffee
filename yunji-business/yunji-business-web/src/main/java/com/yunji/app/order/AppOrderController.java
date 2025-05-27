package com.yunji.app.order;


import com.alipay.api.AlipayApiException;
import com.alipay.api.AlipayClient;
import com.alipay.api.DefaultAlipayClient;
import com.alipay.api.domain.AlipayTradePrecreateModel;
import com.alipay.api.domain.GoodsDetail;
import com.alipay.api.request.AlipayTradePrecreateRequest;
import com.alipay.api.response.AlipayTradePrecreateResponse;
import com.wechat.pay.contrib.apache.httpclient.util.PemUtil;
import com.wechat.pay.java.core.RSAAutoCertificateConfig;
import com.wechat.pay.java.service.payments.jsapi.JsapiService;
import com.wechat.pay.java.service.payments.jsapi.model.Payer;
import com.wechat.pay.java.service.payments.nativepay.model.Amount;
import com.wechat.pay.java.service.payments.nativepay.model.PrepayRequest;
import com.wechat.pay.java.service.payments.nativepay.NativePayService;
import com.wechat.pay.java.service.payments.nativepay.model.PrepayResponse;
import com.yunji.common.base.BaseController;
import com.yunji.common.base.response.Response;
import com.yunji.common.base.response.ResponseHelper;
import com.yunji.common.event.EventConstant;
import com.yunji.common.event.RedissonEventBus;
import com.yunji.common.event.entity.RedissonEvent;
import com.yunji.common.utils.JsonUtil;
import com.yunji.common.utils.TimeUtils;
import com.yunji.coupon.bo.OrderAmtBO;
import com.yunji.coupon.dto.OrderAndCouponDTO;
import com.yunji.coupon.vo.CouponVO;
import com.yunji.order.bo.ListOrderMemberBO;
import com.yunji.order.business.OrderBusiness;
import com.yunji.order.business.remote.AlibabaPayable;
import com.yunji.order.business.remote.WechatPayable;
import com.yunji.order.command.order.OrderStateMachine;
import com.yunji.order.context.convert.OrderConvert;
import com.yunji.order.contstant.PayCode;
import com.yunji.order.domain.OrderDO;
import com.yunji.order.domain.OrderDetailDO;
import com.yunji.order.dto.OrderCreateDTO;
import com.yunji.order.dto.OrderPageDTO;
import com.yunji.order.dto.cmd.OrderPaidCommandDTO;
import com.yunji.order.emuns.OrderCancelTypeEnum;
import com.yunji.order.emuns.OrderStatusEnum;
import com.yunji.order.service.OrderService;
import com.yunji.order.vo.OrderVO;
import com.yunji.order.wechat.WechatCallbackDTO;
import com.yunji.order.wechat.WechatTrade;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import javax.annotation.Resource;
import javax.validation.Valid;
import javax.validation.constraints.NotNull;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import static com.yunji.order.contstant.PayCode.WECHAT_PRIVATE_KEY;
import static java.nio.charset.StandardCharsets.UTF_8;


/**
 * @author : peter-zhu
 * @date : 2025/3/29 14:18
 * @description : 订单
 */
@RestController
@Api(tags = "移动端-订单模块")
@RequestMapping("/gateway/order")
@Slf4j
public class AppOrderController extends BaseController {
    @Resource
    private OrderBusiness orderBusiness;

    @Resource
    private OrderService orderService;

    @ApiOperation("同步历史订单")
    @GetMapping("/syncHistoryOrder")
    public Response<?> syncHistoryOrder() throws Exception {
        OrderPageDTO orderPageDTO = new OrderPageDTO();
        orderPageDTO.setExport(true);
        List<OrderDO> orderDOS = orderService.orderScopeList(orderPageDTO);
        for (OrderDO orderDO : orderDOS) {
            List<OrderDetailDO> details = orderService.getOrderDetailsByOid(orderDO.getOrderId());
            RedissonEventBus.getInstance().publishAsync(new RedissonEvent<>(EventConstant.ORDER_VISUAL_QUEUE_KEY,
                    OrderConvert.convertQueueDTO(orderDO, details)));
        }
        return ResponseHelper.success();
    }

    @ApiOperation("模拟支付成功后的微信回调(前端不用关注)")
    @GetMapping("/testPayCallBack/{orderCode}")
    public Response<?> testPayCallBack(@PathVariable("orderCode") String orderCode) {
        WechatCallbackDTO peterTest = new WechatCallbackDTO(true, orderCode, "peter_test", TimeUtils.zoneDate());
        OrderDO orderByCode = orderBusiness.getOrderByCode(orderCode);
        return ResponseHelper.success(OrderStateMachine.statusChange(new OrderPaidCommandDTO(orderByCode, OrderStatusEnum.PAY_SUCCESS, peterTest)));
    }

    @ApiOperation("下单时计算订单相关金额(如果传优惠券计算优惠券金额)/缓存数据算金额性能高")
    @PostMapping("/getOrderAmt")
    public Response<OrderAmtBO> getOrderAmt(@Valid @RequestBody OrderAndCouponDTO dto) {
        return ResponseHelper.success(orderBusiness.getOrderAmt(dto.getCabinetId(), dto.getOrderDetails(), dto.getCouponId()));
    }

    @ApiOperation("下单时最优惠的优惠券或选择优惠券/优惠券发布信息不是基础数据,无法缓存性能差")
    @PostMapping("/getOptimalCoupon")
    public Response<CouponVO> getOptimalCoupon(@Valid @RequestBody OrderAndCouponDTO dto) {
        return ResponseHelper.success(orderBusiness.getOptimalCoupon(dto));
    }

    @ApiOperation("下单时选择优惠券")
    @GetMapping("/getSelectCoupon/{couponId}")
    public Response<CouponVO> getSelectCoupon(@PathVariable Long couponId) {
        return ResponseHelper.success(orderBusiness.getSelectCoupon(couponId));
    }

    @ApiOperation("订单下单")
    @PostMapping(value = "/createOrder")
    public Response<Long> createOrder(@Valid @RequestBody OrderCreateDTO dto) {
        return ResponseHelper.success(orderBusiness.createOrder(dto));
    }

    @ApiOperation("订单支付")
    @PostMapping("/pay/{orderId}")
    // @ApiImplicitParam(name = "tradeCode", value = "订单ID", dataType = "Integer", dataTypeClass = Integer.class)
    public Response<WechatTrade> pay(@PathVariable @NotNull Long orderId) {
        return ResponseHelper.success(orderBusiness.pay(orderId));
    }

    @ApiOperation("小程序APP获取订单列表")
    @PostMapping("/listByPage")
    public Response<List<OrderVO>> listByPage(@RequestBody ListOrderMemberBO order) {
        List<OrderVO> list = orderBusiness.appGetOrderList(order);
        return ResponseHelper.successWithPage(list);
    }

    @ApiOperation("获取订单详细信息")
    @GetMapping(value = "/queryById")
    public Response<OrderVO> getInfo(@RequestParam("id") Long id) {
        OrderVO order = orderBusiness.appGetOrder(id);
        return ResponseHelper.success(order);
    }

    @ApiOperation("删除订单")
    @PostMapping(value = "/deleteOrder")
    public Response<String> deleteOrder(@RequestParam(name = "orderId") Long orderId) {
        orderBusiness.deleteMemberOrder(orderId);
        return ResponseHelper.success();
    }

    @ApiOperation("关闭订单")
    @PostMapping(value = "/closedOrder")
    public Response<String> cancelOrder(@RequestParam(name = "orderId") Long orderId) {
        orderBusiness.cancelOrder(orderId, OrderCancelTypeEnum.MANUAL);
        return ResponseHelper.success();
    }

    @Resource
    private WechatPayable payable;

    @ApiOperation("微信jsapi下单")
    @PostMapping(value = "/wechatJsapiOrder")
    public Response<String> payJsapiOrder() {
        RSAAutoCertificateConfig config = new RSAAutoCertificateConfig.Builder()
                .merchantId(PayCode.MCH_ID)
                .merchantSerialNumber(PayCode.MCH_SERIAL_NO)
                .privateKey(PemUtil.loadPrivateKey(new ByteArrayInputStream(WECHAT_PRIVATE_KEY.getBytes(UTF_8))))
                .apiV3Key(PayCode.API_V3KEY).build();
        JsapiService service = new JsapiService.Builder().config(config).build();
        com.wechat.pay.java.service.payments.jsapi.model.PrepayRequest request = new com.wechat.pay.java.service.payments.jsapi.model.PrepayRequest();
        request.setAppid("wxed1a97fef55297a3");
        request.setMchid(PayCode.MCH_ID);
        request.setDescription("测试商品");
        request.setOutTradeNo("T20250527150835000001");
        request.setNotifyUrl("https://cs-coofe.lcllq.com/gateway/wechat/trade/callback");
        com.wechat.pay.java.service.payments.jsapi.model.Amount amount = new com.wechat.pay.java.service.payments.jsapi.model.Amount();
        amount.setTotal(1);
        request.setAmount(amount);
        Payer payer = new Payer();
        payer.setOpenid("o0uv261PSkndy2_JcQ3aUK07JEkE");
        request.setPayer(payer);
        com.wechat.pay.java.service.payments.jsapi.model.PrepayResponse response = service.prepay(request);
        System.out.println(JsonUtil.toJsonString(response));
        return ResponseHelper.success();
    }

    @ApiOperation("微信二维码下单")
    @PostMapping(value = "/wechatQrcodeOrder")
    public Response<String> createQrcodeOrder() throws IOException {
        RSAAutoCertificateConfig config = new RSAAutoCertificateConfig.Builder()
                .merchantId(PayCode.MCH_ID)
                .merchantSerialNumber(PayCode.MCH_SERIAL_NO)
                .privateKey(PemUtil.loadPrivateKey(new ByteArrayInputStream(WECHAT_PRIVATE_KEY.getBytes(UTF_8))))
                .apiV3Key(PayCode.API_V3KEY).build();
        NativePayService service = new NativePayService.Builder().config(config).build();
        PrepayRequest request = new PrepayRequest();
        Amount amount = new Amount();
        amount.setTotal(1);
        request.setAmount(amount);
        request.setAppid("wxed1a97fef55297a3");
        request.setMchid(PayCode.MCH_ID);
        request.setDescription("测试商品标题");
        request.setNotifyUrl("https://cs-coofe.lcllq.com/gateway/wechat/trade/callback");
        request.setOutTradeNo("T20250524160835000001");
        PrepayResponse response1 = service.prepay(request);
        System.out.println(response1.getCodeUrl());
        return ResponseHelper.success();
    }

    @Resource
    private AlibabaPayable alibabaPayable;

    @ApiOperation("支付宝二维码下单")
    @PostMapping(value = "/aliQrcodeOrder")
    public Response<String> aliQrcodeOrder() throws IOException, AlipayApiException {
        // 初始化SDK
        AlipayClient alipayClient = new DefaultAlipayClient(alibabaPayable.getAlipayConfig());
        log.info("aliQrcodeOrder alipayClient :{}",alipayClient);
        // 构造请求参数以调用接口
        AlipayTradePrecreateRequest request = new AlipayTradePrecreateRequest();
        log.info("aliQrcodeOrder request :{}",request);
        AlipayTradePrecreateModel model = new AlipayTradePrecreateModel();
        log.info("aliQrcodeOrder model :{}",model);
        model.setOutTradeNo("T20250526135835000002");
        model.setTotalAmount("0.01");
        model.setSubject("拿铁咖啡");
        model.setProductCode("QR_CODE_OFFLINE");
        request.setBizModel(model);
        AlipayTradePrecreateResponse response = alipayClient.certificateExecute(request);
        System.out.println(response.getQrCode());
//        model.setSellerId("2021004132669559");
//        model.setBody("无糖 少冰");
//        List<GoodsDetail> goodsDetails = new ArrayList<>();
//        GoodsDetail goods = new GoodsDetail();
//        goods.setGoodsName("拿铁咖啡");
//        goods.setQuantity(1L);
//        goods.setPrice("0.01");
//        goods.setGoodsId("2932321");
//        goodsDetails.add(goods);
//        model.setGoodsDetail(goodsDetails);
        return ResponseHelper.success();
    }
}
