package com.tothefor.maven;


import cn.hutool.crypto.SecureUtil;

import java.nio.charset.StandardCharsets;

public class VirtualPaymentUtils {


    /**
     * 虚拟支付 - 支付签名（pay_sig）
     * <p>
     * 官方算法：pay_sig = to_hex(hmac_sha256(app_key, uri + '&' + post_body))
     * <ul>
     *     <li>uri：不带 query 的接口路径，需以 / 开头，如 /xpay/query_user_balance</li>
     *     <li>app_key：虚拟支付基础配置中对应环境的 AppKey</li>
     *     <li>post_body：与实际请求体逐字节一致的 JSON 字符串</li>
     * </ul>
     *
     * @param uri      接口路径（不带 query，如 /xpay/query_user_balance）
     * @param postBody 请求体（与实际发送的 body 完全一致）
     * @param appKey   现网环境（或沙箱缓解key）
     * @see <a href="https://developers.weixin.qq.com/miniprogram/dev/platform-capabilities/business-capabilities/virtual-payment.html#_2-5-%E7%AD%BE%E5%90%8D%E8%AF%A6%E8%A7%A3">微信官方文档 - 签名详解</a>
     */
    public static String calcPaySig(String uri, String postBody, String appKey) {
        return hmacSha256Hex(appKey, uri + "&" + postBody);
    }

    /**
     * 虚拟支付 - 用户态签名（signature）
     * <p>
     * 官方算法：signature = to_hex(hmac_sha256(session_key, post_body))
     * <ul>
     *     <li>session_key：小程序登录 code2Session 返回的 session_key</li>
     *     <li>post_body：与实际请求体逐字节一致的 JSON 字符串</li>
     * </ul>
     *
     * @param postBody   请求体（与实际发送的 body 完全一致）
     * @param sessionKey 登录态 session_key
     * @see <a href="https://developers.weixin.qq.com/miniprogram/dev/platform-capabilities/business-capabilities/virtual-payment.html#_2-5-%E7%AD%BE%E5%90%8D%E8%AF%A6%E8%A7%A3">微信官方文档 - 签名详解</a>
     */
    public static String calcSignature(String postBody, String sessionKey) {
        return hmacSha256Hex(sessionKey, postBody);
    }


    /**
     * HMAC-SHA256 并以小写十六进制输出
     */
    private static String hmacSha256Hex(String key, String msg) {
        return SecureUtil.hmacSha256(key.getBytes(StandardCharsets.UTF_8))
                .digestHex(msg.getBytes(StandardCharsets.UTF_8));
    }
}
