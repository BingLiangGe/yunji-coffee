package com.yunji.common.trade.service;

import cn.hutool.http.HttpUtil;
import com.alibaba.fastjson2.JSONObject;
import com.google.common.collect.Lists;
import com.google.gson.Gson;
import com.wechat.pay.java.core.RSAAutoCertificateConfig;
import com.wechat.pay.java.core.http.*;
import com.wechat.pay.java.service.payments.jsapi.JsapiService;
import com.wechat.pay.java.service.payments.jsapi.model.Payer;
import com.wechat.pay.java.service.payments.jsapi.model.PrepayResponse;
import com.wechat.pay.java.service.payments.nativepay.NativePayService;
import com.wechat.pay.java.service.payments.nativepay.model.Amount;
import com.wechat.pay.java.service.payments.nativepay.model.PrepayRequest;
import com.wechat.pay.java.service.refund.RefundService;
import com.wechat.pay.java.service.refund.model.AmountReq;
import com.wechat.pay.java.service.refund.model.CreateRequest;
import com.wechat.pay.java.service.refund.model.Refund;
import com.yunji.common.constant.CacheCode;
import com.yunji.common.trade.context.constant.PayCode;
import com.yunji.common.exception.ServiceException;
import com.yunji.common.trade.context.validate.WechatValidate;
import com.yunji.common.trade.entity.bo.*;
import com.yunji.common.trade.entity.dto.*;
import com.yunji.common.trade.entity.request.ApiCallbackRequest;
import com.yunji.common.trade.entity.request.WechatTransferRequest;
import com.yunji.common.trade.entity.response.LoginResponse;
import com.yunji.common.trade.entity.response.WechatTransferEntity;
import com.yunji.common.trade.entity.request.WechatTransferInfo;
import com.yunji.common.trade.factory.ApiInterfaceFactory;
import com.yunji.common.utils.JsonUtil;
import com.yunji.common.utils.RandomUtils;

import com.yunji.common.trade.config.WechatPayConfig;
import com.yunji.common.utils.StringUtils;
import com.yunji.common.utils.TimeUtils;
import com.yunji.common.utils.bean.BeanUtils;
import com.yunji.common.utils.http.HttpUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.Assert;

import java.math.BigDecimal;
import java.util.*;
import java.util.concurrent.TimeUnit;

import static com.yunji.common.constant.CacheCode.WECHAT_LOGIN_CODE;
import static com.yunji.common.trade.context.constant.PayCode.*;


@Slf4j
@Service(ApiInterfaceFactory.WECHAT)
public class WechatService implements IPaymentEngine ,ILoginEngine{

    private static WechatPayConfig config;

    @Autowired
    protected void setConfig(WechatPayConfig config) {
        WechatService.config = config;}

    private static final String RSA = "RSA";

    private static final String CNY = "CNY";

    private static final String TRANSFER_SCENE_ID = "1005";

    private static final String OCCUPATION = "岗位类型";

    private static final String REMUNERATION = "报酬说明";

    @Override
    public <T> T pay(PayBO payBO,Class<T> cls) {
        JsapiService service = new JsapiService.Builder().config(config.initConfig()).build();
        com.wechat.pay.java.service.payments.jsapi.model.PrepayRequest request = new com.wechat.pay.java.service.payments.jsapi.model.PrepayRequest();
        request.setAppid(config.appid);
        request.setMchid(PayCode.MCH_ID);
        request.setOutTradeNo(payBO.getTradeNo());
        request.setNotifyUrl(config.noticeURLPayable);
        request.setDescription(payBO.getProductName());
        com.wechat.pay.java.service.payments.jsapi.model.Amount amount = new com.wechat.pay.java.service.payments.jsapi.model.Amount();
        amount.setTotal(payBO.getAmount().multiply(BigDecimal.TEN).multiply(BigDecimal.TEN).intValue());
        Payer payer = new Payer();
        payer.setOpenid(payBO.getUserSign());
        request.setAmount(amount);
        request.setPayer(payer);
        PrepayResponse response = null;
        WechatPrePayDTO dto = new WechatPrePayDTO();
        try {
            response = service.prepay(request);
            String prepayId = response.getPrepayId();
            String packageStr = "prepay_id=" + prepayId;
            String timestamp = System.currentTimeMillis() + "";
            String nonce = RandomUtils.randomString(32);
            String ciphertext = config.buildSign(timestamp, nonce, packageStr);
            dto.setAppId(config.appid);
            dto.setTimestamp(timestamp);
            dto.setPackageStr(packageStr);
            dto.setNonceStr(nonce);
            dto.setMchId(MCH_ID);
            dto.setPrepayId(prepayId);
            dto.setSignType(RSA);
            dto.setSign(ciphertext);
        } catch (Exception e) {
            throw new ServiceException(e.getMessage());
        }
        return cls.cast(dto);
    }

    @Override
    public String generatePayQrCode(QrCodePayBO bo) {
        NativePayService service = new NativePayService.Builder().config(config.initConfig()).build();
        PrepayRequest request = new PrepayRequest();
        Amount amount = new Amount();
        amount.setTotal(bo.getAmount().multiply(BigDecimal.TEN).multiply(BigDecimal.TEN).intValue());
        request.setOutTradeNo(bo.getTradeNo());
        request.setAppid(config.appid);
        request.setMchid(PayCode.MCH_ID);
        request.setDescription(bo.getProductName());
        request.setNotifyUrl(config.noticeURLPayable);
        request.setAmount(amount);
        String codeUrl = "";
        try {
            log.debug("WechatPaymentService Pay PrepayRequest：{},tradeNo:{}", JsonUtil.toJsonString(request),bo.getTradeNo());
            com.wechat.pay.java.service.payments.nativepay.model.PrepayResponse response = service.prepay(request);
            log.debug("WechatPaymentService Pay PrepayResponse：{},tradeNo:{}", JsonUtil.toJsonString(response),bo.getTradeNo());
            codeUrl = response.getCodeUrl();
        } catch (Exception e) {
            throw new ServiceException(e.getMessage());
        }
        return codeUrl;
    }

    @Override
    public ApiResponseDTO transfer(TransferBO bo) {
        RSAAutoCertificateConfig transferConfig = config.initConfig();
        String encryptName = transferConfig.createEncryptor().encrypt(bo.getPayee());
        WechatTransferRequest request = new WechatTransferRequest();
        request.setUserName(encryptName);
        request.setAppid(config.appid);
        request.setOpenid(bo.getPayeeSign());
        request.setTransferAmount(bo.getTransferAmount().multiply(BigDecimal.TEN).multiply(BigDecimal.TEN).intValue());
        request.setTransferRemark(bo.getTransferRemark());
        request.setOutBillNo(bo.getTransferNO());
        request.setTransferSceneId(TRANSFER_SCENE_ID);
        WechatTransferInfo info = new WechatTransferInfo();
        info.setInfoType(OCCUPATION);
        info.setInfoContent(bo.getTransferRemark());
        WechatTransferInfo info2 = new WechatTransferInfo();
        info2.setInfoType(REMUNERATION);
        info2.setInfoContent(bo.getTransferRemark());
        request.setTransferSceneReportInfos(Lists.newArrayList(info,info2));
        HttpRequest httpRequest = new HttpRequest.Builder()
                .httpMethod(HttpMethod.POST)
                .url(PayCode.WECHAT_TRADE_PAYOUT)
                .headers(config.initHeaders())
                .body(createRequestBody(request))
                .build();
        AbstractHttpClient client = new DefaultHttpClientBuilder().config(transferConfig).build();
        HttpResponse<WechatTransferEntity> httpResponse = client.execute(httpRequest, WechatTransferEntity.class);
        return null;
    }

    @Override
    public ApiResponseDTO refund(RefundBO bo) {
        com.wechat.pay.java.service.refund.RefundService service = new RefundService.Builder().config(config.initConfig()).build();
        AmountReq amount = new AmountReq();
        amount.setTotal(bo.getAmount().multiply(BigDecimal.TEN).multiply(BigDecimal.TEN).longValue());
        amount.setRefund(bo.getRefundAmount().multiply(BigDecimal.TEN).multiply(BigDecimal.TEN).longValue());
        amount.setCurrency(CNY);
        CreateRequest request = new CreateRequest();
        request.setAmount(amount);
        request.setOutTradeNo(bo.getTradeNo());
        request.setOutRefundNo(bo.getRefundNo());
        request.setNotifyUrl(config.noticeURLRefund);
        try {
            log.debug("WechatPaymentService refund CreateRequest：{},tradeNo:{}", JsonUtil.toJsonString(request),bo.getTradeNo());
            Refund refund = service.create(request);
            log.debug("WechatPaymentService refund Refund：{},tradeNo:{}", JsonUtil.toJsonString(refund),bo.getTradeNo());
        } catch (Exception e) {
            throw new ServiceException(e.getMessage());
        }
        return null;
    }

    @Override
    public boolean payCallback(ApiCallbackRequest request) {
        String requestBody = WechatValidate.checkSignAndGetBody(request.getRequest(),config);
        WechatPayCallbackDTO dto = JsonUtil.readValue(requestBody, WechatPayCallbackDTO.class);
        log.debug("WechatPaymentService payCallback dto{}",dto);
        return false;
    }

    @Override
    public boolean transferCallback(ApiCallbackRequest request) {
        String requestBody = WechatValidate.checkSignAndGetBody(request.getRequest(), config);
        log.debug("WechatPaymentService transferCallback requestBody:{}", JsonUtil.toJsonString(requestBody));
        return false;
    }

    @Override
    public boolean refundCallback(ApiCallbackRequest request) {
        String requestBody = WechatValidate.checkSignAndGetBody(request.getRequest(), config);
        WechatRefundCallbackDTO dto = JsonUtil.readValue(requestBody, WechatRefundCallbackDTO.class);
        log.debug("WechatPaymentService refundCallback dto{}",dto);
        return false;
    }


    private static RequestBody createRequestBody(Object request) {
        return new JsonRequestBody.Builder().body(new Gson().toJson(request)).build();
    }

    public static void productShipment(ShipmentBO bo) {
        try {
            String token = config.getCredentialToken();
            log.info("【微信物流】,微信Token:{}", token);
            Assert.isTrue(BeanUtils.isNotNull(token), "获取微信Token失败");
            String url = StringUtils.format(WECHAT_ORDER_LOGISTICS, token);
            Map<String, Object> param = new HashMap<>();
            param.put("delivery_mode", 1); // 1、统一发货
            param.put("logistics_type", 4); // 用户自提
            Map<String, Object> orderParam = new HashMap<>();
            orderParam.put("order_number_type", 2); // 微信交易流水号
            orderParam.put("transaction_id", bo.getTradeNo());
            param.put("order_key", orderParam);
            Map<String, Object> payerParam = new HashMap<>();
            payerParam.put("openid", bo.getUserSign());
            param.put("payer", payerParam);
            List<Map<String, Object>> list = new ArrayList<>();
            Map<String, Object> shipping = new HashMap<>();
            //FIXME 这里多个商品
            //shipping.put("item_desc", order.getProductName());
            list.add(shipping);
            param.put("shipping_list", list);
            param.put("upload_time", TimeUtils.zoneDate());
            log.info("【微信物流】微信参数信息：{}", param);
            String resp = HttpUtils.json(url, JSONObject.toJSONString(param));
            JSONObject result = JSONObject.parseObject(resp);
            Long code = BeanUtils.getLong(result.getInteger("errcode"), 999999999L);
            if (Objects.equals(code, 40001L)) {
                String key = CacheCode.WECHAT_CREDENTIAL_TOKEN + config.appid + "_" + config.secret;
                config.redisCache.delete(key);
            }
            Assert.isTrue(Objects.equals(code, 0L), "发货失败");
            log.info("【微信物流】响应结果:{}", resp);
        } catch (Exception e) {
            log.error("微信发货失败");
        }
    }

    /*-----------------------------------------------登录---------------------------------------------------*/

    @Override
    public Map<String,Object> getLoginCode() {
        // 生成唯一状态码
        String state = UUID.randomUUID().toString().replace("-", "");
        // 构建二维码URL
        String url = StringUtils.format(WECHAT_QRCODE_CODE,config.webAppId,config.noticeUrlQrcode,state);
        // 保存状态到Redis (有效期5分钟)
        config.redisCache.set(WECHAT_LOGIN_CODE+state,"login",5, TimeUnit.MINUTES);
        HashMap<String, Object> map = new HashMap<>();
        map.put("state",state);
        map.put("qrcodeUrl",url);
        return map;
    }

    @Override
    public LoginResponse qrcodeLogin(String code, String state) {
        log.info("WechatService qrcodeLogin code：{}，state：{}", code, state);
        ServiceException.throwException(!config.redisCache.hasKey(WECHAT_LOGIN_CODE+state),"登录code已过期,请重新获取二维码");
        String url = StringUtils.format(WECHAT_QRCODE_ACCESS_TOKEN,config.webAppId,config.webSecret,code,state);
        String response = HttpUtil.get(url);
        log.info("WechatService qrcodeLogin response:{}", JsonUtil.toJsonString(response));
        LoginResponse param = JsonUtil.readValue(response, LoginResponse.class);
        log.info("WechatService qrcodeLogin param:{}", JsonUtil.toJsonString(param));
        return param;
    }

//        老版本微信转账
//        TransferBatchService service = new TransferBatchService.Builder().config(config.initConfig()).build();
//        InitiateBatchTransferRequest request = new InitiateBatchTransferRequest();
//        TransferDetailInput input = new TransferDetailInput();
//        input.setOpenid(bo.getPayeeSign());
//        input.setTransferAmount(bo.getTransferAmount().multiply(BigDecimal.TEN).multiply(BigDecimal.TEN).longValue());
//        input.setUserName(bo.getPayee());
//        input.setTransferRemark(bo.getTransferRemark());
//        input.setOutDetailNo(bo.getTransferNO());
//        request.setTransferDetailList(Lists.newArrayList(input));
//        request.setAppid(config.appid);
//        request.setOutBatchNo(bo.getTransferNO());
//        request.setTransferSceneId(TransferSceneId);
//        request.setBatchName(bo.getTransferRemark());
//        request.setBatchRemark(bo.getTransferRemark());
//        request.setTotalAmount(bo.getTransferAmount().multiply(BigDecimal.TEN).multiply(BigDecimal.TEN).longValue());
//        request.setTotalNum(bo.getTransferNums());
//        try {
//            service.initiateBatchTransfer(request);
//        } catch (Exception e) {
//            throw new ServiceException(e.getMessage());
//        }
}
