<div align="center">

<img src="docs/images/logo.svg" alt="weixin-virtual-payment Logo" width="112" />

# weixin-virtual-payment

### 微信小程序虚拟支付 · Java 签名 / 验签 / 加解密工具包

> 支付签名 · 用户态签名 · 回调验签 · 消息解密 · Java 8 兼容
>

[简体中文](README.md)
· [微信官方文档](https://developers.weixin.qq.com/miniprogram/dev/platform-capabilities/business-capabilities/virtual-payment.html) · [GitHub](https://github.com/HEEKDragonOne/weixin-virtual-payment)

[![JDK 8+](https://img.shields.io/badge/JDK-8%2B-orange?logo=openjdk&logoColor=white)](https://openjdk.org/)
[![Maven](https://img.shields.io/badge/Maven-1.0.0.RELEASE-blue?logo=apachemaven&logoColor=white)](pom.xml)
[![License](https://img.shields.io/badge/license-Apache%202.0-blue)](LICENSE)

</div>

---

**weixin-virtual-payment** 面向微信小程序虚拟支付场景，把微信官方 Java 示例收敛为一组可直接调用的 Java API：服务端
API 的 **支付签名 `pay_sig`**、**用户态签名 `signature`**，以及消息推送的 **URL 验签** 与 **安全模式消息解密**。

---

## 📑 目录

- [🚀 快速开始](#quickstart)
    - [引入依赖](#install)
    - [使用](#useDemo)

- [📅 更新日志](#changelog)
- [📄 许可证](#license)

---

<a id="features"></a>

## 🚀 快速开始

<a id="install"></a>

### 引入依赖

```xml

<dependency>
    <groupId>com.tothefor.maven</groupId>
    <artifactId>weixin-virtual-payment</artifactId>
    <version>1.0.0</version>
</dependency>
```

<a id="useDemo"></a>

### 使用

#### payData构造

```java
Map<String, Object> signDataMap = new HashMap<>();
signDataMap.put("offerId", offerId);
signDataMap.put("buyQuantity", buyQuantity);
signDataMap.put("env", env);
signDataMap.put("currencyType", "CNY");
signDataMap.put("productId", productId);
signDataMap.put("goodsPrice", goodsPrice);
signDataMap.put("outTradeNo", outTradeNo);
signDataMap.put("attach", attach);
String signData = JSONObject.toJSONString(signDataMap);

String paySig = VirtualPaymentUtils.calcPaySig("requestVirtualPayment", signData, appKey); // 虚拟支付基础配置中对应环境的 AppKey
Striing signature = VirtualPaymentUtils.calcSignature(signData, session_key); // 小程序登录 code2Session 返回的 session_key
```

#### 接收消息推送

在微信后台保存时，微信官方会调该接口进行验证。（非实际用户支付后的回调） 测试回调：

```java
/**
 * 构建官方加解密实例（token / encodingAesKey / appId 均取自配置）
 *
 */
private WXBizMsgCrypt buildCrypt() throws AesException {
    return new WXBizMsgCrypt(weChatProperties.getToken(), weChatProperties.getEncodingAesKey(), weChatProperties.getAppId());
}

/**
 * GET：URL 验证（微信后台「提交配置」时发起）
 *
 * <p>协议：signature = sha1(sort(token, timestamp, nonce))，验签通过后原样返回 echostr
 */
@GetMapping("/callback")
public String validateUrl(@RequestParam("signature") String signature,
                          @RequestParam("timestamp") String timestamp,
                          @RequestParam("nonce") String nonce,
                          @RequestParam("echostr") String echostr) {
    try {
        if (buildCrypt().verifyUrl(signature, timestamp, nonce)) {
            // 验签通过，原样返回 echostr 
            return echostr;
        }
        // 验签失败 
    } catch (AesException e) {
        // 异常 
    }
    // 返回空串而非异常，避免微信侧一直重试
    return "";
}
```

实际回调（用户成功支付后的回调）：

```java
/**
 * POST：安全模式消息推送（支付成功后微信主动回调发货）
 *
 * <p>URL 参数：signature / timestamp / nonce / msg_signature / encrypt_type=aes（安全模式下）
 * 消息体：{"ToUserName":"xxx", "Encrypt":"密文"}（MP 后台「数据格式」须选 JSON）
 * 回包：直接返回纯文本 "success"
 */
@PostMapping("/callback")
public String receiveMessage(@RequestParam Map<String, String> params,
                             @RequestBody String body) {
    String timestamp = params.get("timestamp");
    String nonce = params.get("nonce");
    String msgSignature = params.get("msg_signature");
    String encryptType = params.get("encrypt_type");

    // 仅支持 JSON 数据格式（MP 后台「数据格式」须选 JSON），
    // 包体格式不符会解析异常，微信侧会自动重试
    JSONObject bodyJson = JSON.parseObject(body);
    String encrypt = bodyJson.getString("Encrypt");

    // 官方示例：验 msg_signature + AES-256-CBC 解密 + appid 校验
    String plainMsg;
    try {
        plainMsg = buildCrypt().decryptMsg(msgSignature, timestamp, nonce, encrypt);
    } catch (AesException e) {
        return "error";
    }
    // 解密后明文： plainMsg
    JSONObject msg = JSON.parseObject(plainMsg);
    String event = msg.getString("Event");
    // 其他处理逻辑......
    return "success";
}
```

<a id="modules"></a>

## 📅 更新日志

| 版本              | 说明                                                        |
|-----------------|-----------------------------------------------------------|
| `1.0.0.RELEASE` | 初始版本：支付签名与用户态签名工具；微信官方 AES 示例 JSON 化移植，提供 URL 验签与安全模式消息解密 |

---

<a id="license"></a>

## 📄 许可证

本项目基于 [Apache License 2.0](LICENSE) 开源。

其中 `com.tothefor.maven.wxaes` 包移植自微信公众平台官方示例代码，保留原版权声明（Copyright © 1998-2014 Tencent Inc.）。

---

<div align="center">

**Copyright © 2026 HEEKDragonOne. All Rights Reserved.**

[GitHub](https://github.com/HEEKDragonOne/weixin-virtual-payment) · [www.tothefor.com](http://www.tothefor.com)

</div>
