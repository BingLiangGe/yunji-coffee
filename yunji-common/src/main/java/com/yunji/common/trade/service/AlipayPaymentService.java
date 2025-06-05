package com.yunji.common.trade.service;


import com.alipay.api.AlipayApiException;
import com.alipay.api.AlipayClient;
import com.alipay.api.DefaultAlipayClient;
import com.alipay.api.domain.AlipayFundTransUniTransferModel;
import com.alipay.api.domain.AlipayTradePrecreateModel;
import com.alipay.api.domain.AlipayTradeRefundModel;
import com.alipay.api.domain.Participant;
import com.alipay.api.request.AlipayFundTransUniTransferRequest;
import com.alipay.api.request.AlipayTradePrecreateRequest;
import com.alipay.api.request.AlipayTradeRefundRequest;
import com.alipay.api.response.AlipayFundTransUniTransferResponse;
import com.alipay.api.response.AlipayTradePrecreateResponse;
import com.alipay.api.response.AlipayTradeRefundResponse;
import com.yunji.common.constant.HTTPStatus;
import com.yunji.common.exception.ServiceException;

import com.yunji.common.trade.entity.bo.PayBO;
import com.yunji.common.trade.entity.bo.QrCodePayBO;
import com.yunji.common.trade.entity.bo.RefundBO;
import com.yunji.common.trade.entity.bo.TransferBO;
import com.yunji.common.trade.config.AlibabaPayConfig;
import com.yunji.common.trade.entity.dto.PayDTO;
import com.yunji.common.trade.entity.request.ApiCallbackRequest;
import com.yunji.common.trade.factory.TradePaymentsFactory;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

@Slf4j
@Service(TradePaymentsFactory.ALIPAY)
public class AlipayPaymentService implements IPaymentEngine {

    private static AlibabaPayConfig config;

    @Autowired
    protected void setConfig(AlibabaPayConfig config) {AlipayPaymentService.config = config;}

    private static final String TRANSFER_BIZSCENE = "DIRECT_TRANSFER";

    private static final String TRANSFER_PRODUCT_CODE = "TRANS_ACCOUNT_NO_PWD";

    private static final String IDENTITY_TYPE = "ALIPAY_LOGON_ID";

    private static final String QR_CODE_OFFLINE = "QR_CODE_OFFLINE";

    @Override
    public PayDTO pay(PayBO bo) {
        //        DefaultAlipayClient alipayClient = new DefaultAlipayClient(config.initConfig());
//        AlipayTradeAppPayRequest request = new AlipayTradeAppPayRequest();
//        AlipayTradeAppPayModel model = new AlipayTradeAppPayModel();
//        model.setOutTradeNo(bo.getTradeNo());
//        model.setTotalAmount(bo.getAmount().toString());
//        model.setSubject(bo.getProductName());
//        request.setBizModel(model);
//        try {
//            AlipayTradeAppPayResponse response = alipayClient.certificateExecute(request);
//        } catch (AlipayApiException e) {
//            throw new RuntimeException(e.getMessage());
//        }
        return null;
    }

    @Override
    public String qrcodePay(QrCodePayBO bo) {
        AlipayTradePrecreateResponse response = null;
        try {
        AlipayClient alipayClient = new DefaultAlipayClient(config.initConfig());
        AlipayTradePrecreateRequest request = new AlipayTradePrecreateRequest();
        AlipayTradePrecreateModel model = new AlipayTradePrecreateModel();
        model.setOutTradeNo(bo.getTradeNo());
        model.setTotalAmount(bo.getAmount().toString());
        model.setSubject(bo.getProductName());
        model.setProductCode(QR_CODE_OFFLINE);
        request.setBizModel(model);
        request.setNotifyUrl(config.noticeURLPayable);
            response = alipayClient.certificateExecute(request);
        } catch (AlipayApiException e) {
            log.error("");
            throw new RuntimeException(e.getMessage());
        }
        return response.getQrCode();
    }

    @Override
    public boolean transfer(TransferBO bo)  {
        AlipayFundTransUniTransferResponse response = null;
        try {
            AlipayClient alipayClient = new DefaultAlipayClient(config.initConfig());
            AlipayFundTransUniTransferRequest request = new AlipayFundTransUniTransferRequest();
            AlipayFundTransUniTransferModel model = new AlipayFundTransUniTransferModel();
            model.setOutBizNo(bo.getTransferNO());
            model.setTransAmount(bo.getTransferAmount().toString());
            model.setBizScene(TRANSFER_BIZSCENE);
            model.setProductCode(TRANSFER_PRODUCT_CODE);
            model.setOrderTitle(bo.getTransferRemark());
            Participant payeeInfo = new Participant();
            payeeInfo.setIdentityType(IDENTITY_TYPE);
            payeeInfo.setIdentity(bo.getPayeeSign());
            payeeInfo.setName(bo.getPayee());
            model.setPayeeInfo(payeeInfo);
            request.setBizModel(model);
            request.setNotifyUrl(config.noticeURLTransfer);
            response = alipayClient.certificateExecute(request);
            log.info("支付宝转账信息 :{}",response.getSubMsg());
        } catch (AlipayApiException e) {
            throw new RuntimeException(e);
        }
        return response.getSubCode().equals(HTTPStatus.SUCCESS);
    }

    @Override
    public boolean refund(RefundBO bo){
        try {
        AlipayClient alipayClient = new DefaultAlipayClient(config.initConfig());
        AlipayTradeRefundRequest request = new AlipayTradeRefundRequest();
        AlipayTradeRefundModel model = new AlipayTradeRefundModel();
        model.setOutTradeNo(bo.getTradeNo());
        model.setRefundAmount(bo.getRefundAmount().toString());
        model.setRefundReason(bo.getRefundRemark());
        request.setBizModel(model);
        request.setNotifyUrl(config.noticeURLRefund);
        AlipayTradeRefundResponse reponse = alipayClient.certificateExecute(request);
        } catch (AlipayApiException e) {
            throw new ServiceException(e.getMessage());
        }
        return false;
    }

    @Override
    public boolean payCallback(ApiCallbackRequest request) {

        return false;
    }

    @Override
    public boolean transferCallback(ApiCallbackRequest request) {
        return false;
    }

    @Override
    public boolean refundCallback(ApiCallbackRequest request) {
        return false;
    }

}
