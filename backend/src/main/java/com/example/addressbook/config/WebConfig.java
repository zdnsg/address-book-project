package com.example.addressbook.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        registry.addMapping("/api/**")
                // 修复：从只允许 "http://localhost:8080"
                // 改为允许 "*" (所有来源)，以支持从 file:/// 访问
                .allowedOrigins("*")
                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")
                .allowedHeaders("*");
        // 注意：在真实生产环境中，allowedOrigins("*") 是不安全的
        // 但对于我们本地 file:/// 调试来说，这是必须的。
    }
}