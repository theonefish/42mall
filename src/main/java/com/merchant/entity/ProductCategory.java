package com.merchant.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

/**
 * 商品分类实体类
 * 
 * 对应数据库中的商品分类表，存储商品分类信息
 * 
 * @author Merchant Team
 * @version 1.0.0
 * @since 2024-04-15
 */
@Data
@Entity
@Table(name = "product_categories")
public class ProductCategory {
    
    /**
     * 分类ID
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    /**
     * 分类名称
     */
    @Column(name = "name", nullable = false, length = 100)
    private String name;
    
    /**
     * 分类描述
     */
    @Column(name = "description", length = 500)
    private String description;
    
    /**
     * 父分类ID
     */
    @Column(name = "parent_id")
    private Long parentId;
    
    /**
     * 分类图标
     */
    @Column(name = "icon_url", length = 255)
    private String iconUrl;
    
    /**
     * 排序权重
     */
    @Column(name = "sort_order")
    private Integer sortOrder = 0;
    
    /**
     * 是否启用
     */
    @Column(name = "enabled", nullable = false)
    private Boolean enabled = true;
    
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
