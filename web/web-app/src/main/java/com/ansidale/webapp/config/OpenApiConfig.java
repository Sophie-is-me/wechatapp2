package com.ansidale.webapp.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;

import org.springdoc.core.models.GroupedOpenApi;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

	// 全局 OpenAPI 信息
	@Bean
	public OpenAPI openAPI() {
		return new OpenAPI()
				.info(new Info()
						.title("会员福利")
						.version("v1.0")
						.description("用户端接口文档"));
	}
	// 用户端接口分组（替代 default）
	@Bean
	public GroupedOpenApi userApi() {
		return GroupedOpenApi.builder()
				.group("用户端接口")          // 分组名
				.pathsToMatch("/app/**","/login/**")
				.build();
	}
}





