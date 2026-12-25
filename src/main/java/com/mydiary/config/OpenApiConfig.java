package com.mydiary.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * OpenAPI（Swagger）文档配置
 *
 * @author my-diary
 */
@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI myDiaryOpenApi() {
        return new OpenAPI().info(new Info()
                .title("my-diary API")
                .description("my-diary 日记应用后端接口文档")
                .version("v1.0.0"));
    }
}
