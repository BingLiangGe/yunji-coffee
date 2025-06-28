package com.yunji.common.trade.config;


import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson2.JSONObject;
import com.wechat.pay.contrib.apache.httpclient.auth.AutoUpdateCertificatesVerifier;
import com.wechat.pay.contrib.apache.httpclient.auth.PrivateKeySigner;
import com.wechat.pay.contrib.apache.httpclient.auth.WechatPay2Credentials;
import com.wechat.pay.contrib.apache.httpclient.util.PemUtil;
import com.wechat.pay.java.core.RSAAutoCertificateConfig;

import com.wechat.pay.java.core.http.HttpHeaders;
import com.wechat.pay.java.core.http.MediaType;
import com.yunji.common.cache.RedisCache;
import com.yunji.common.constant.CacheCode;
import com.yunji.common.trade.context.constant.PayCode;
import com.yunji.common.trade.enums.PayMode;
import com.yunji.common.utils.StringUtils;
import com.yunji.common.utils.TimeUtils;
import com.yunji.common.utils.bean.BeanUtils;
import com.yunji.common.utils.http.HttpUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.util.Assert;

import javax.annotation.Resource;
import java.io.ByteArrayInputStream;
import java.security.*;
import java.util.*;
import java.util.concurrent.TimeUnit;

import static com.yunji.common.trade.context.constant.PayCode.*;
import static com.yunji.common.trade.context.constant.PayCode.API_V3KEY;
import static java.nio.charset.StandardCharsets.UTF_8;

@Slf4j
@Component
public class WechatPayConfig {

    @Value("${wechat.web.appid}")
    public String webAppId;
    @Value("${wechat.web.secret}")
    public String webSecret;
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
    @Value("${wechat.callback.qrcode:xxx}")
    public String noticeUrlQrcode;
    @Value("${wechat.member.secret:xxx}")
    public String secret;
    @Value("${wechat.credential.refresh:false}")
    private boolean refresh;
    private static final String ALGORITHM = "SHA256withRSA";

    @Resource
    public  RedisCache redisCache;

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

    /**
     * @return AutoUpdateCertificatesVerifier 自动更新证书验证程序
     * @Title getVerifier
     * @Desc 获取自动更新证书验证程序
     * @Date 2024-04-11 20:09:56
     */
    public AutoUpdateCertificatesVerifier getVerifier() {
        // 加载商家私钥
        PrivateKey merchantPrivateKey = PemUtil.loadPrivateKey(new ByteArrayInputStream(WECHAT_PRIVATE_KEY.getBytes(UTF_8)));
        // 初始化商家私钥签名器
        PrivateKeySigner keySigner = new PrivateKeySigner(MCH_SERIAL_NO, merchantPrivateKey);
        // 初始化微信凭证
        WechatPay2Credentials credentials = new WechatPay2Credentials(MCH_ID, keySigner);
        // 使用自动更新的签名验证器,不需要传入证书
        return new AutoUpdateCertificatesVerifier(credentials, API_V3KEY.getBytes(UTF_8));
    }

    public String getCredentialToken() {
        String key = CacheCode.WECHAT_CREDENTIAL_TOKEN + appid + "_" + secret;
        if (Boolean.TRUE.equals(redisCache.hasKey(key))) {
            return redisCache.get(key);
        }
        // 用频率限制为 1万次 每分钟，每天限制调用 50万 次
        // 不能直接使用map
        HashMap<String, Object> param = new JSONObject();
        param.put("grant_type", "client_credential");
        param.put("appid", appid);
        param.put("secret", secret);
        param.put("force_refresh", refresh);
        String params = JSON.toJSONString(param);
        String url = WECHAT_ACCESS_TOKEN;
        log.info("【微信凭据】API: url {},参数:{}", url, params);
        String s = HttpUtils.json(url, params);
        JSONObject result = JSONObject.parseObject(s);
        log.info("【微信凭据】API: 返回 {}", result);
        Assert.isTrue(result.containsKey("access_token"), StringUtils.format("【微信凭据】错误码:{}, 错误信息:{}", result.getString("errcode"), result.getString("errmsg")));
        String token = result.getString("access_token");
        Integer time = BeanUtils.getInteger(result.getInteger("expires_in"), 7200);
        redisCache.set(key, token, time, TimeUnit.SECONDS);
        return token;
    }
}
