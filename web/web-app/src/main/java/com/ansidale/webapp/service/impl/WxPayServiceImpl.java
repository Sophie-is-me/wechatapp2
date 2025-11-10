package com.ansidale.webapp.service.impl;



import com.ansidale.entity.Product;
import com.ansidale.utils.allresult.BizException;
import com.ansidale.utils.loginconfig.LoginUserHolder;
import com.ansidale.utils.util.AssertUtil;
import com.ansidale.utils.util.OrderNoUtil;
import com.ansidale.webapp.config.WxPayConfig;
import com.ansidale.webapp.mapper.ProductMapper;
import com.ansidale.webapp.service.ProductService;
import com.wechat.pay.java.service.payments.jsapi.JsapiService;
import com.wechat.pay.java.service.payments.jsapi.model.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.security.KeyFactory;
import java.security.PrivateKey;
import java.security.Signature;
import java.security.spec.PKCS8EncodedKeySpec;
import java.util.Base64;
import java.util.Map;
import java.util.UUID;

@Service
public class WxPayServiceImpl {

    @Autowired
    private WxPayConfig wxPayConfig;
    @Autowired
    private ProductMapper productMapper;

    //返回前端所需要的预支付id
    public Map<String,Object> createOrder(Long productId) throws IOException {
        Product product = productMapper.selectById(productId);
        AssertUtil.notNull(product, 500, "商品不存在");
        // 创建微信支付订单
        JsapiService service = new JsapiService.Builder().config(wxPayConfig.Config()).build();
        PrepayRequest request = new PrepayRequest();
        request.setAppid(wxPayConfig.getAppId());
        request.setMchid(wxPayConfig.getMchId());
        request.setDescription(product.getDescription());
        request.setOutTradeNo(OrderNoUtil.generate("ORD"));
        request.setNotifyUrl(wxPayConfig.getNotifyUrl());

        // 金额
        Amount amountObj = new Amount();
        amountObj.setTotal(product.getPrice().intValue());
        amountObj.setCurrency("CNY");
        request.setAmount(amountObj);

        // 用户
        Payer payer = new Payer();
        payer.setOpenid(LoginUserHolder.getLoginUser().getOpenId());
        request.setPayer(payer);

        PrepayResponse response = service.prepay(request);// 创建预支付订单

        try {
            return generateJsapiPayParams(response.getPrepayId());
        } catch (Exception e) {
            throw new BizException(500, "微信支付创建订单失败：" + e.getMessage());
        }
    }
    //返回前端调用jsapi所有的支付参数
    private Map<String, Object> generateJsapiPayParams(String prepayId) throws Exception {
        String timeStamp = String.valueOf(System.currentTimeMillis() / 1000);//秒级时间戳
        String nonceStr = UUID.randomUUID().toString().replaceAll("-", "");//随机字符串
        String packageStr = "prepay_id=" + prepayId;//预支付id
        String signType = "RSA";//签名类型

// 拼接待签名字符串
        String message = wxPayConfig.getAppId() + "\n" +
                timeStamp + "\n" +
                nonceStr + "\n" +
                packageStr + "\n";
// 用私钥签名
        PrivateKey privateKey = loadPrivateKey(wxPayConfig.getPrivateKeyPath());
        String paySign = sign(message, privateKey);
// 返回给前端
        return Map.of(
                "timeStamp", timeStamp,
                "nonceStr", nonceStr,
                "package", packageStr,
                "signType", signType,
                "paySign", paySign
        );
    }

    /**
     * 使用商户私钥对字符串进行RSA签名
     */
    public static String sign(String message, PrivateKey privateKey) throws Exception {
        Signature sign = Signature.getInstance("SHA256withRSA");
        sign.initSign(privateKey);
        sign.update(message.getBytes(StandardCharsets.UTF_8));
        return Base64.getEncoder().encodeToString(sign.sign());
    }

    /**
     * 从 PEM 文件加载商户私钥
     */
    public static PrivateKey loadPrivateKey(String pemPath) throws Exception {
        String privateKeyPem = new String(java.nio.file.Files.readAllBytes(java.nio.file.Paths.get(pemPath)))
                .replace("-----BEGIN PRIVATE KEY-----", "")
                .replace("-----END PRIVATE KEY-----", "")
                .replaceAll("\\s", "");
        byte[] decoded = Base64.getDecoder().decode(privateKeyPem);
        PKCS8EncodedKeySpec keySpec = new PKCS8EncodedKeySpec(decoded);
        return KeyFactory.getInstance("RSA").generatePrivate(keySpec);
    }

}

