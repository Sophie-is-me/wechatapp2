package com.ansidale.utils.loginconfig;

import org.bouncycastle.crypto.params.ParametersWithID;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;


@Configuration
public class WebMvcConfiguration implements WebMvcConfigurer {
    // 注册拦截器
    @Autowired
    private AuthenticationInterceptor authenticationInterceptor;

    @Override// 拦截器注册
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(this.authenticationInterceptor)
                .addPathPatterns("/app/**")// 拦截路径
                .excludePathPatterns("/login/**");// 排除路径

        registry.addInterceptor(this.authenticationInterceptor)
                .addPathPatterns("/admin/**") // admin路径
                .excludePathPatterns("/login/**");
    }

    @Configuration// 配置文件上传路径
    public class WebConfig implements WebMvcConfigurer {
        @Override
        public void addResourceHandlers(ResourceHandlerRegistry registry) {
            registry.addResourceHandler("/uploads/**")
                    .addResourceLocations("file:C:/Users/gzh/Pictures/uploads/");
        }
    }


}
