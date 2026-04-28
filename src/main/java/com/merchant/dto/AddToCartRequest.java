package com.merchant.dto;

import lombok.Data;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

/**
 * 添加购物车请求DTO
 * 
 * 用于添加购物车请求的数据传输
 * 
 * @author Merchant Team
 * @version 1.0.0
 * @since 2024-04-15
 */
@Data
public class AddToCartRequest {
    
    /**
     * 商品ID
     */
    @NotNull(message = "商品ID不能为空")
    private Long productId;
    
    /**
     * 商品数量
     */
    @Min(value = 1, message = "商品数量至少为1")
    private Integer quantity = 1;
}
