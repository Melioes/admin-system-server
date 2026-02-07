package com.example.demo.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.CorsRegistry;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    @Autowired
    private JwtInterceptor jwtInterceptor; // 注入保安

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        // 注册拦截器
        registry.addInterceptor(jwtInterceptor)
                .addPathPatterns("/**")            // 默认拦截所有路径
                .excludePathPatterns(
                        "/menu/**",       // 💡 新增：临时排除菜单树接口，方便浏览器直接测试
                        "/user/page",
                        "/user/test/error",
                        "/refresh",
                        "/login",// 💡 关键：设置白名单（不需要Token）
                        "/register"           // 注册接口
                );
    }

    @Override
    public void addCorsMappings(CorsRegistry registry) {
        // 你原有的跨域配置保持不变
        registry.addMapping("/**")
                .allowedOriginPatterns("*")
                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")
                .allowedHeaders("*")
                .allowCredentials(true)
                .maxAge(3600);
    }
}