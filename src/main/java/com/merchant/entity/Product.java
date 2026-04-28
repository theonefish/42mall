package com.merchant.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 商品实体类
 * 
 * 对应数据库中的商品表，存储商品基本信息
 * 
 * @author Merchant Team
 * @version 1.0.0
 * @since 2024-04-15
 */
@Data
@Entity
@Table(name = "products")
public class Product {
    
    /**
     * 商品ID
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    /**
     * 商品名称
     */
    @Column(name = "name", nullable = false, length = 200)
    private String name;
    
    /**
     * 商品描述
     */
    @Column(name = "description", columnDefinition = "TEXT")
    private String description;
    
    /**
     * 商品价格
     */
    @Column(name = "price", nullable = false)
    private BigDecimal price;
    
    /**
     * 原价（用于显示折扣）
     */
    @Column(name = "original_price")
    private BigDecimal originalPrice;
    
    /**
     * 库存数量
     */
    @Column(name = "stock_quantity", nullable = false)
    private Integer stockQuantity = 0;
    
    /**
     * 分类ID
     */
    @Column(name = "category_id")
    private Long categoryId;
    
    /**
     * 商品图片URL
     */
    @Column(name = "image_url", length = 255)
    private String imageUrl;
    
    /**
     * 分类名称（非数据库字段，仅用于API返回）
     */
    @Transient
    private String categoryName;
    
    /**
     * 商品状态：ACTIVE-上架，INACTIVE-下架
     */
    @Column(name = "status", nullable = false, length = 20)
    @Enumerated(EnumType.STRING)
    private ProductStatus status = ProductStatus.ACTIVE;
    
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
    
    /**
     * 商品状态枚举
     */
    public enum ProductStatus {
        /**
         * 上架状态
         */
        ACTIVE,
        /**
         * 下架状态
         */
        INACTIVE
    }
}
