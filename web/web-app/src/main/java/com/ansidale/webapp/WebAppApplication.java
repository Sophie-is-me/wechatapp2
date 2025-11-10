package com.ansidale.webapp;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = {"com.ansidale.webapp","com.ansidale.utils"})
@MapperScan("com.ansidale.webapp.mapper")  // 指定Mapper接口所在的包
public class WebAppApplication {

    public static void main(String[] args) {
        SpringApplication.run(WebAppApplication.class, args);
    }

}
