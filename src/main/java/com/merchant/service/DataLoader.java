package com.merchant.service;

import com.merchant.entity.Product;
import com.merchant.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

/**
 * 数据初始化服务
 * 
 * 在应用启动时初始化一些示例数据
 * 
 * @author Merchant Team
 * @version 1.0.0
 * @since 2024-04-15
 */
@Component
public class DataLoader implements CommandLineRunner {
    
    @Autowired
    private ProductRepository productRepository;
    
    /**
     * 应用启动时执行数据初始化
     * 
     * @param args 命令行参数
     * @throws Exception 初始化异常
     */
    @Override
    public void run(String... args) throws Exception {
        // 检查是否已有数据
        if (productRepository.count() == 0) {
            // 初始化示例商品数据
            Product product1 = new Product();
            product1.setName("高端无线耳机");
            product1.setDescription("高品质无线蓝牙耳机，支持主动降噪，提供卓越音质体验");
            product1.setPrice(new BigDecimal("899.00"));
            product1.setOriginalPrice(new BigDecimal("1299.00"));
            product1.setStockQuantity(100);
            product1.setCategoryId(1L);
            product1.setImageUrl("/images/earphones.svg");
            productRepository.save(product1);
            
            Product product2 = new Product();
            product2.setName("智能手表");
            product2.setDescription("多功能智能手表，支持心率监测、睡眠追踪、GPS定位");
            product2.setPrice(new BigDecimal("1299.00"));
            product2.setOriginalPrice(new BigDecimal("1599.00"));
            product2.setStockQuantity(50);
            product2.setCategoryId(1L);
            product2.setImageUrl("/images/watch.svg");
            productRepository.save(product2);
            
            Product product3 = new Product();
            product3.setName("时尚背包");
            product3.setDescription("简约设计时尚背包，大容量分区，适合日常通勤和旅行");
            product3.setPrice(new BigDecimal("499.00"));
            product3.setOriginalPrice(new BigDecimal("699.00"));
            product3.setStockQuantity(200);
            product3.setCategoryId(2L);
            product3.setImageUrl("/images/backpack.svg");
            productRepository.save(product3);
            
            Product product4 = new Product();
            product4.setName("机械键盘");
            product4.setDescription("RGB背光机械键盘，青轴手感，支持宏编程");
            product4.setPrice(new BigDecimal("699.00"));
            product4.setOriginalPrice(new BigDecimal("899.00"));
            product4.setStockQuantity(80);
            product4.setCategoryId(1L);
            product4.setImageUrl("/static/images/keyboard.jpg");
            productRepository.save(product4);
            
            Product product5 = new Product();
            product5.setName("无线鼠标");
            product5.setDescription("人体工学无线鼠标，多设备切换，长续航");
            product5.setPrice(new BigDecimal("299.00"));
            product5.setOriginalPrice(new BigDecimal("399.00"));
            product5.setStockQuantity(150);
            product5.setCategoryId(1L);
            product5.setImageUrl("/images/mouse.svg");
            productRepository.save(product5);
            
            System.out.println("示例商品数据初始化完成！");
        }
    }
}
