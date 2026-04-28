package com.merchant.service;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.core.io.ClassPathResource;
import org.springframework.jdbc.datasource.init.DatabasePopulatorUtils;
import org.springframework.jdbc.datasource.init.ResourceDatabasePopulator;

import javax.sql.DataSource;

/**
 * 数据库初始化服务
 * 
 * 在应用启动时自动创建数据库表结构和初始化数据
 * 
 * @author Merchant Team
 * @version 1.0.0
 * @since 2024-04-15
 */
@Configuration
public class DatabaseInitializer {
    
    /**
     * 数据库初始化配置
     * 
     * @param dataSource 数据源
     * @return CommandLineRunner 数据库初始化器
     */
    @Bean
    public CommandLineRunner initDatabase(DataSource dataSource) {
        return args -> {
            try {
                // 检查数据源是否可用
                dataSource.getConnection().close();
                
                // 创建数据库初始化器
                ResourceDatabasePopulator populator = new ResourceDatabasePopulator();
                populator.setSqlScriptEncoding("UTF-8");
                populator.addScript(new ClassPathResource("schema.sql"));
                
                // 执行初始化脚本
                DatabasePopulatorUtils.execute(populator, dataSource);
                
                System.out.println("========================================");
                System.out.println("数据库初始化完成！");
                System.out.println("========================================");
            } catch (Exception e) {
                System.err.println("数据库初始化失败: " + e.getMessage());
                System.err.println("注意：这可能是数据库连接问题，请检查：");
                System.err.println("1. MySQL 服务是否启动");
                System.err.println("2. 数据库 '42mall' 是否存在");
                System.err.println("3. 数据库配置是否正确");
                // 不中断应用启动
            }
        };
    }
}
