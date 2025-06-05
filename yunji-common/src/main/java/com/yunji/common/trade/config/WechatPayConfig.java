package com.yunji.common.trade.config;


import com.wechat.pay.contrib.apache.httpclient.util.PemUtil;
import com.wechat.pay.java.core.RSAAutoCertificateConfig;

import com.wechat.pay.java.core.http.HttpHeaders;
import com.wechat.pay.java.core.http.MediaType;
import com.yunji.common.trade.constant.PayCode;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.io.ByteArrayInputStream;
import java.security.*;
import java.util.Base64;
import static java.nio.charset.StandardCharsets.UTF_8;

@Component
public class WechatPayConfig {

    @Value("${wechat.member.appid:wxed1a97fef55297a3}")
    public String appid;
    @Value("${wechat.callback.payable:xxx}")
    public String noticeURLPayable;
    @Value("${wechat.callback.recharge:xxx}")
    public String noticeURLRecharge;
    @Value("${wechat.callback.refund:xxx}")
    public String noticeURLRefund;
    @Value("${wechat.callback.payout:xxx}")
    public String noticeURLPayout;

    private final String ALGORITHM = "SHA256withRSA";

    public RSAAutoCertificateConfig initConfig() {
        return new RSAAutoCertificateConfig.Builder()
                .merchantId(PayCode.MCH_ID)
                .merchantSerialNumber(PayCode.MCH_SERIAL_NO)
                .privateKey(PemUtil.loadPrivateKey(new ByteArrayInputStream(PayCode.WECHAT_PRIVATE_KEY.getBytes(UTF_8))))
                .apiV3Key(PayCode.API_V3KEY).build();
    }

    public String buildSign(String timestamp, String nonce, String packageStr) throws NoSuchAlgorithmException, InvalidKeyException, SignatureException {
        //应用id
        String build = appid + "\n" + timestamp + "\n" + nonce + "\n" + packageStr + "\n";
        byte[] message = build.getBytes(UTF_8);
        PrivateKey merchantPrivateKey = PemUtil.loadPrivateKey(new ByteArrayInputStream(PayCode.WECHAT_PRIVATE_KEY.getBytes(UTF_8)));
        Signature sign = Signature.getInstance(ALGORITHM);
        sign.initSign(merchantPrivateKey);
        sign.update(message);
        return Base64.getEncoder().encodeToString(sign.sign());
    }

    public HttpHeaders initHeaders(){
        HttpHeaders headers = new HttpHeaders();
        headers.addHeader("Accept", MediaType.APPLICATION_JSON.getValue());
        headers.addHeader("Content-Type", MediaType.APPLICATION_JSON.getValue());
        headers.addHeader("Wechatpay-Serial",initConfig().createEncryptor().getWechatpaySerial());
        return headers;
    }

}
