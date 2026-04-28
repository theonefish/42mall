package com.merchant.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.multipart.MultipartResolver;
import org.springframework.web.multipart.support.StandardServletMultipartResolver;

/**
 * 文件上传配置类
 * 
 * 配置文件上传相关设置
 * 
 * @author Merchant Team
 * @version 1.0.0
 * @since 2024-04-15
 */
@Configuration
public class UploadConfig {
    
    /**
     * 配置multipart解析器
     * 
     * @return MultipartResolver multipart解析器
     */
    @Bean
    public MultipartResolver multipartResolver() {
        StandardServletMultipartResolver resolver = new StandardServletMultipartResolver();
        return resolver;
    }
}
