package com.yunji.common.trade.service;

import com.google.common.collect.Lists;
import com.wechat.pay.java.service.payments.jsapi.JsapiService;
import com.wechat.pay.java.service.payments.jsapi.model.Payer;
import com.wechat.pay.java.service.payments.jsapi.model.PrepayResponse;
import com.wechat.pay.java.service.payments.nativepay.NativePayService;
import com.wechat.pay.java.service.payments.nativepay.model.Amount;
import com.wechat.pay.java.service.payments.nativepay.model.PrepayRequest;
import com.wechat.pay.java.service.refund.RefundService;
import com.wechat.pay.java.service.refund.model.AmountReq;
import com.wechat.pay.java.service.refund.model.CreateRequest;
import com.wechat.pay.java.service.transferbatch.TransferBatchService;
import com.wechat.pay.java.service.transferbatch.model.InitiateBatchTransferRequest;
import com.wechat.pay.java.service.transferbatch.model.TransferDetailInput;
import com.yunji.common.trade.constant.PayCode;
import com.yunji.common.exception.ServiceException;
import com.yunji.common.trade.factory.TradePaymentsFactory;
import com.yunji.common.trade.entity.bo.PayBO;
import com.yunji.common.trade.entity.bo.QrCodePayBO;
import com.yunji.common.trade.entity.bo.RefundBO;
import com.yunji.common.trade.entity.bo.TransferBO;
import com.yunji.common.trade.entity.dto.PayDTO;
import com.yunji.common.utils.JsonUtil;
import com.yunji.common.utils.RandomUtils;

import com.yunji.common.trade.config.WechatPayConfig;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.math.BigDecimal;


@Slf4j
@Service(TradePaymentsFactory.WECHAT)
public class WechatPaymentService implements IPaymentEngine {

    @Resource
    private WechatPayConfig config;

    private final String RSA = "RSA";

    private final String CNY = "CNY";

    private final String TransferSceneId = "1000";

    @Override
    public PayDTO pay(PayBO payBO) {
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
        PayDTO dto = new PayDTO();
        try {
            response = service.prepay(request);
            log.info("微信支付响应：{}", JsonUtil.toJsonString(response));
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
        return dto;
    }

    @Override
    public String qrcodePay(QrCodePayBO bo) {
        NativePayService service = new NativePayService.Builder().config(config.initConfig()).build();
        PrepayRequest request = new PrepayRequest();
        Amount amount = new Amount();
        amount.setTotal(bo.getAmount());
        request.setOutTradeNo(bo.getTradeNo());
        request.setAppid(config.appid);
        request.setMchid(PayCode.MCH_ID);
        request.setDescription(bo.getProductName());
        request.setNotifyUrl(config.noticeURLPayable);
        String codeUrl = "";
        try {
            com.wechat.pay.java.service.payments.nativepay.model.PrepayResponse response = service.prepay(request);
            codeUrl = response.getCodeUrl();
        } catch (Exception e) {
            throw new ServiceException(e.getMessage());
        }
        return codeUrl;
    }

    @Override
    public boolean transfer(TransferBO bo) {
        TransferBatchService service = new TransferBatchService.Builder().config(config.initConfig()).build();
        InitiateBatchTransferRequest request = new InitiateBatchTransferRequest();
        TransferDetailInput input = new TransferDetailInput();
        input.setOpenid(bo.getPayeeSign());
        input.setTransferAmount(bo.getTransferAmount());
        input.setUserName(bo.getPayee());
        input.setTransferRemark(bo.getTransferRemark());
        input.setOutDetailNo(bo.getTransferNO());
        request.setTransferDetailList(Lists.newArrayList(input));
        request.setAppid(config.appid);
        request.setOutBatchNo(bo.getTransferNO());
        request.setTransferSceneId(TransferSceneId);
        request.setBatchName(bo.getTransferRemark());
        request.setBatchRemark(bo.getTransferRemark());
        request.setTotalAmount(bo.getTransferAmount());
        request.setTotalNum(bo.getTransferNums());
        try {
            service.initiateBatchTransfer(request);
        } catch (Exception e) {
            throw new ServiceException(e.getMessage());
        }
        return true;
    }

    @Override
    public boolean refund(RefundBO bo) {
        com.wechat.pay.java.service.refund.RefundService service = new RefundService.Builder().config(config.initConfig()).build();
        AmountReq amount = new AmountReq();
        amount.setTotal(bo.getAmount().longValue());
        amount.setRefund(bo.getRefundAmount().longValue());
        amount.setCurrency(CNY);
        CreateRequest request = new CreateRequest();
        request.setAmount(amount);
        request.setOutTradeNo(bo.getTradeNo());
        request.setOutRefundNo(bo.getRefundNo());
        request.setNotifyUrl(config.noticeURLRefund);
        try {
            service.create(request);
        } catch (Exception e) {
            throw new ServiceException(e.getMessage());
        }
        return true;
    }
}
