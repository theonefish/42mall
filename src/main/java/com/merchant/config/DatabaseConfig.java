package com.merchant.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;
import org.springframework.jdbc.datasource.init.DatabasePopulator;
import org.springframework.jdbc.datasource.init.ResourceDatabasePopulator;

/**
 * 数据库初始化配置类
 * 
 * 配置数据库初始化脚本执行
 * 
 * @author Merchant Team
 * @version 1.0.0
 * @since 2024-04-15
 */
@Configuration
public class DatabaseConfig {
    
    /**
     * 配置数据库初始化器
     * 
     * @return DatabasePopulator 数据库初始化器
     */
    @Bean
    public DatabasePopulator databasePopulator() {
        ResourceDatabasePopulator populator = new ResourceDatabasePopulator();
        populator.setSqlScriptEncoding("UTF-8");
        populator.addScript(new ClassPathResource("schema.sql"));
        return populator;
    }
}
