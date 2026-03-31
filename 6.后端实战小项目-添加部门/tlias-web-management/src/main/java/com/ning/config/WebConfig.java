package com.ning.config;

import com.ning.interceptor.DemoInterceptor;
import com.ning.interceptor.TokenInterceptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

/*
* 配置类
* */
@Configuration
public class WebConfig implements WebMvcConfigurer {
    @Autowired
    private TokenInterceptor demoInterceptor;
    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry// /*表示拦截一级路径如：/emps，/emps/*表示拦截emps下的一级路径，/**表示拦截所有路径
                .addInterceptor(demoInterceptor).addPathPatterns("/**")
                .excludePathPatterns("/login");

    }
}
