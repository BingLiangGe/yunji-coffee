package com.yunji.common.trade.service;


import com.alipay.api.AlipayApiException;
import com.yunji.common.trade.entity.bo.PayBO;
import com.yunji.common.trade.entity.bo.QrCodePayBO;
import com.yunji.common.trade.entity.bo.RefundBO;
import com.yunji.common.trade.entity.bo.TransferBO;
import com.yunji.common.trade.entity.dto.PayDTO;
import com.yunji.common.trade.entity.request.ApiCallbackRequest;

public interface IPaymentEngine {

    PayDTO pay(PayBO bo);

    String qrcodePay(QrCodePayBO bo);

    boolean transfer(TransferBO bo);

    boolean refund(RefundBO bo);

    boolean payCallback(ApiCallbackRequest request);

    boolean transferCallback(ApiCallbackRequest request);

    boolean refundCallback(ApiCallbackRequest request);

}
