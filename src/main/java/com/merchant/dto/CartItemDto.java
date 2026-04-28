package com.merchant.dto;

import lombok.Data;

/**
 * 购物车项DTO
 * 
 * 用于前端展示购物车项信息
 * 
 * @author Merchant Team
 * @version 1.0.0
 * @since 2024-04-15
 */
@Data
public class CartItemDto {
    
    /**
     * 购物车项ID
     */
    private Long id;
    
    /**
     * 商品ID
     */
    private Long productId;
    
    /**
     * 商品名称
     */
    private String productName;
    
    /**
     * 商品图片
     */
    private String productImage;
    
    /**
     * 商品价格
     */
    private Double productPrice;
    
    /**
     * 商品数量
     */
    private Integer quantity;
    
    /**
     * 小计金额
     */
    private Double subtotal;
    
    /**
     * 用户ID
     */
    private Long userId;
}
