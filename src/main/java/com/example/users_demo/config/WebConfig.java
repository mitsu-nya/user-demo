package com.example.users_demo.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Override
    public void addInterceptors(InterceptorRegistry registry) {

        registry.addInterceptor(new LoginCheckInterceptor())
                .addPathPatterns("/**") // 全てのURLに適用
                .excludePathPatterns(
                        "/login",
                        "/logout",
                        "/register",
                        "/register-success",
                        "/css/**",
                        "/js/**",
                        "/images/**"
                );
    }
}