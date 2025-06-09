package com.yunji.common.trade.service;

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
import com.yunji.common.trade.context.constant.PayCode;
import com.yunji.common.exception.ServiceException;
import com.yunji.common.trade.context.validate.WechatValidate;
import com.yunji.common.trade.entity.dto.*;
import com.yunji.common.trade.entity.request.ApiCallbackRequest;
import com.yunji.common.trade.entity.request.WechatTransferRequest;
import com.yunji.common.trade.entity.response.WechatTransferEntity;
import com.yunji.common.trade.entity.request.WechatTransferInfo;
import com.yunji.common.trade.factory.TradePaymentsFactory;
import com.yunji.common.trade.entity.bo.PayBO;
import com.yunji.common.trade.entity.bo.QrCodePayBO;
import com.yunji.common.trade.entity.bo.RefundBO;
import com.yunji.common.trade.entity.bo.TransferBO;
import com.yunji.common.utils.JsonUtil;
import com.yunji.common.utils.RandomUtils;

import com.yunji.common.trade.config.WechatPayConfig;
import lombok.extern.slf4j.Slf4j;
import org.apache.poi.ss.formula.functions.T;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;


@Slf4j
@Service(TradePaymentsFactory.WECHAT)
public class WechatPaymentService implements IPaymentEngine {

    private static WechatPayConfig config;

    @Autowired
    protected void setConfig(WechatPayConfig config) {WechatPaymentService.config = config;}

    private static final String RSA = "RSA";

    private static final String CNY = "CNY";

    private static final String TRANSFER_SCENE_ID = "1005";

    private static final String OCCUPATION = "岗位名称";

    private static final String REMUNERATION = "报酬说明";

    @Override
    public <T> T pay(PayBO payBO,Class<T> cls) {
        JsapiService service = new JsapiService.Builder().config(config.initConfig()).build();
        com.wechat.pay.java.service.payments.jsapi.model.PrepayRequest request = new com.wechat.pay.java.service.payments.jsapi.model.PrepayRequest();
        request.setAppid(config.appid);
        request.setMchid(PayCode.MCH_ID);
        request.setOutTradeNo(payBO.getTradeNo());
        request.setNotifyUrl(config.noticeURLPayable);
        com.wechat.pay.java.service.payments.jsapi.model.Amount amount = new com.wechat.pay.java.service.payments.jsapi.model.Amount();
        amount.setTotal(payBO.getAmount().multiply(BigDecimal.TEN).multiply(BigDecimal.TEN).intValue());
        Payer payer = new Payer();
        payer.setOpenid(payBO.getUserSign());
        PrepayResponse response = null;
        WechatPrePayDTO dto = new WechatPrePayDTO();
        try {
            response = service.prepay(request);
            log.info("WechatPaymentService Pay PrepayResponse：{}", JsonUtil.toJsonString(response));
            String prepayId = response.getPrepayId();
            String timestamp = System.currentTimeMillis() + "";
            String nonce = RandomUtils.randomString(32);
            String ciphertext = config.buildSign(timestamp, nonce, prepayId);
            dto.setAppId(config.appid);
            dto.setTimestamp(timestamp);
            dto.setNonceStr(nonce);
            dto.setPrepayId(prepayId);
            dto.setSignType(RSA);
            dto.setPaySign(ciphertext);
        } catch (Exception e) {
            throw new ServiceException(e.getMessage());
        }
        return cls.cast(dto);
    }

    @Override
    public String qrcodePay(QrCodePayBO bo) {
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
