package com.mydiary.config;

import com.mydiary.common.constant.AppConst;
import com.mydiary.common.interceptor.LoginInterceptor;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/**
 * Web MVC 配置（跨域、登录拦截器）
 *
 * @author my-diary
 */
@Configuration
@RequiredArgsConstructor
public class WebConfig implements WebMvcConfigurer {

    private final AppProperties appProperties;

    private final LoginInterceptor loginInterceptor;

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping(AppConst.Web.API_PREFIX + "/**")
                .allowedOrigins(appProperties.getCors().getAllowedOrigins().toArray(new String[0]))
                .allowedMethods(HttpMethod.GET.name(), HttpMethod.POST.name(),
                        HttpMethod.PUT.name(), HttpMethod.DELETE.name(),
                        HttpMethod.PATCH.name(), HttpMethod.OPTIONS.name())
                .allowCredentials(true)
                .maxAge(AppConst.Web.CORS_MAX_AGE_SECONDS);
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(loginInterceptor)
                .addPathPatterns(AppConst.Web.API_PREFIX + "/**")
                // 登录 / 注册本身不需要登录态
                .excludePathPatterns(
                        AppConst.Auth.LOGIN,
                        AppConst.Auth.REGISTER,
                        AppConst.Web.HEALTH,
                        // 接口文档资源
                        AppConst.Web.SWAGGER_UI + "/**",
                        AppConst.Web.SWAGGER_UI + ".html",
                        AppConst.Web.API_DOCS + "/**");
    }
}
