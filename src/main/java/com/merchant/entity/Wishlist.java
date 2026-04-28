package com.merchant.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

/**
 * 心愿清单实体类
 * 
 * 对应数据库中的心愿清单表，存储用户收藏的商品
 * 
 * @author Merchant Team
 * @version 1.0.0
 * @since 2024-04-15
 */
@Data
@Entity
@Table(name = "wishlists")
public class Wishlist {
    
    /**
     * 心愿清单ID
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
     * 商品名称
     */
    @Column(name = "product_name", length = 255)
    private String productName;
    
    /**
     * 商品描述
     */
    @Column(name = "product_description", columnDefinition = "TEXT")
    private String productDescription;
    
    /**
     * 商品图片URL
     */
    @Column(name = "product_image_url", length = 255)
    private String productImageUrl;
    
    /**
     * 商品价格
     */
    @Column(name = "product_price")
    private Double productPrice;
    
    /**
     * 添加时间
     */
    @Column(name = "added_at", nullable = false)
    private LocalDateTime addedAt;
    
    /**
     * 实体保存前的回调方法
     */
    @PrePersist
    protected void prePersist() {
        LocalDateTime now = LocalDateTime.now();
        this.addedAt = now;
    }
}
