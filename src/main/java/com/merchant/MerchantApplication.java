package com.merchant;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * 42mall主应用启动类
 * 
 * 项目名称：The Precision Merchant（精密商人）
 * 项目描述：高端电商平台，采用"建筑工作室"设计理念
 * 
 * @author Merchant Team
 * @version 1.0.0
 * @since 2024-04-15
 */
@SpringBootApplication
public class MerchantApplication {
    
    public static void main(String[] args) {
        SpringApplication.run(MerchantApplication.class, args);
        System.out.println("========================================");
        System.out.println("42mall 电商平台启动成功！");
        System.out.println("访问地址：http://localhost:8080");
        System.out.println("========================================");
    }
}
