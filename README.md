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
```java
xxxxx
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
