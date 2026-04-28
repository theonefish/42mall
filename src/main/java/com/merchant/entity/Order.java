package com.merchant.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * 订单实体类
 * 
 * 对应数据库中的订单表，存储用户订单信息
 * 
 * @author Merchant Team
 * @version 1.0.0
 * @since 2024-04-15
 */
@Data
@Entity
@Table(name = "orders")
public class Order {
    
    /**
     * 订单ID
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    /**
     * 订单编号（唯一）
     */
    @Column(name = "order_number", nullable = false, unique = true, length = 50)
    private String orderNumber;
    
    /**
     * 用户ID
     */
    @Column(name = "user_id", nullable = false)
    private Long userId;
    
    /**
     * 订单总金额
     */
    @Column(name = "total_amount", nullable = false)
    private BigDecimal totalAmount;
    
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
     * 商品数量
     */
    @Column(name = "product_quantity", nullable = false)
    private Integer productQuantity = 1;
    
    /**
     * 订单状态
     * PENDING-待支付，PAID-已支付，SHIPPED-已发货，DELIVERED-已签收，CANCELLED-已取消
     */
    @Column(name = "status", nullable = false, length = 20)
    @Enumerated(EnumType.STRING)
    private OrderStatus status = OrderStatus.PENDING;
    
    /**
     * 收货地址
     */
    @Column(name = "shipping_address", columnDefinition = "TEXT")
    private String shippingAddress;
    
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
     * 订单状态枚举
     */
    public enum OrderStatus {
        /**
         * 待支付
         */
        PENDING,
        /**
         * 已支付
         */
        PAID,
        /**
         * 已发货
         */
        SHIPPED,
        /**
         * 已签收
         */
        DELIVERED,
        /**
         * 已取消
         */
        CANCELLED
    }
}
