package com.yunji.common.trade.service;


import com.alipay.api.AlipayApiException;
import com.yunji.common.trade.entity.bo.PayBO;
import com.yunji.common.trade.entity.bo.QrCodePayBO;
import com.yunji.common.trade.entity.bo.RefundBO;
import com.yunji.common.trade.entity.bo.TransferBO;
import com.yunji.common.trade.entity.dto.PayDTO;

public interface IPaymentEngine {

    PayDTO pay(PayBO bo) throws AlipayApiException;

    String qrcodePay(QrCodePayBO bo) throws AlipayApiException;

    boolean transfer(TransferBO bo) throws AlipayApiException;

    boolean refund(RefundBO bo) throws AlipayApiException;

}
