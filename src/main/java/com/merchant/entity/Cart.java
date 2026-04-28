package com.merchant.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 购物车实体类
 * 
 * 对应数据库中的购物车表，存储用户购物车信息
 * 
 * @author Merchant Team
 * @version 1.0.0
 * @since 2024-04-15
 */
@Data
@Entity
@Table(name = "carts")
public class Cart {
    
    /**
     * 购物车ID
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    /**
     * 用户ID
     */
    @Column(name = "user_id", nullable = false)
    private Long userId;
    
    /**
     * 商品ID
     */
    @Column(name = "product_id", nullable = false)
    private Long productId;
    
    /**
     * 商品名称（快照）
     */
    @Column(name = "product_name", length = 200)
    private String productName;
    
    /**
     * 商品图片URL（快照）
     */
    @Column(name = "product_image", length = 255)
    private String productImage;
    
    /**
     * 商品价格（快照）
     */
    @Column(name = "price", nullable = false)
    private Double price;
    
    /**
     * SKU信息
     */
    @Column(name = "sku", length = 100)
    private String sku;
    
    /**
     * 购买数量
     */
    @Column(name = "quantity", nullable = false)
    private Integer quantity = 1;
    
    /**
     * 创建时间
     */
    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;
    
    /**
     * 更新时间
     */
    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;
    
    /**
     * 实体保存前的回调方法
     */
    @PrePersist
    protected void prePersist() {
        LocalDateTime now = LocalDateTime.now();
        this.createdAt = now;
        this.updatedAt = now;
    }
    
    /**
     * 实体更新前的回调方法
     */
    @PreUpdate
    protected void preUpdate() {
        this.updatedAt = LocalDateTime.now();
    }
}
