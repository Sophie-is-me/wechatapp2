package com.ansidale.webapp.config;

import com.wechat.pay.java.core.Config;
import com.wechat.pay.java.core.RSAPublicKeyConfig;
import lombok.Data;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;
import org.springframework.util.FileCopyUtils;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

@Configuration
@Data
public class WxPayConfig {

    @Value("${wxpay.mch-id}")
    private String mchId;

    @Value("${wxpay.appid}")
    private String appId;

    @Value("${wxpay.notify-url}")
    private String notifyUrl;

    @Value("${wxpay.mch-serial-no}")
    private String mchSerialNo;

    @Value("${wxpay.private-key-path}")
    private String privateKeyPath;

    @Value("${wxpay.api-v3-key}")
    private String apiV3Key;

    @Value("${wxpay.wx-public-key}")
    private String wxPublicKeyPath;

    @Value("${wxpay.wx-public-key-id}")
    private String wxPublicKeyId;

    /**
     * 创建微信支付配置
     */
    @Bean
    public Config Config() throws IOException {
        // 1. 从 classpath 复制文件到系统临时目录（兼容 jar 运行）
        File tempPrivateKey = copyToTempFile(privateKeyPath);
        File tempPublicKey = copyToTempFile(wxPublicKeyPath);

        // 2. 构建微信支付配置
        return new RSAPublicKeyConfig.Builder()
                .merchantId(mchId)
                .merchantSerialNumber(mchSerialNo)
                .apiV3Key(apiV3Key)
                .privateKeyFromPath(tempPrivateKey.getAbsolutePath())  // ✅ 正确传入路径
                .publicKeyFromPath(tempPublicKey.getAbsolutePath())
                .publicKeyId(wxPublicKeyId)
                .build();
    }

    /**
     * 将 classpath 下的文件复制到临时文件中
     */
    private File copyToTempFile(String resourcePath) throws IOException {
        ClassPathResource resource = new ClassPathResource(resourcePath);
        File tempFile = File.createTempFile("wxpay_", "_" + resource.getFilename());
        try (FileOutputStream fos = new FileOutputStream(tempFile)) {
            FileCopyUtils.copy(resource.getInputStream(), fos);
        }
        tempFile.deleteOnExit(); // JVM 退出时自动清理
        return tempFile;
    }
}




