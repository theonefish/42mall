package com.merchant.dto;

import lombok.Data;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

/**
 * 订单详情DTO
 * 
 * 用于前端展示订单详情
 * 
 * @author Merchant Team
 * @version 1.0.0
 * @since 2024-04-15
 */
@Data
public class OrderDetailDto {
    
    /**
     * 订单ID
     */
    private Long id;
    
    /**
     * 订单编号
     */
    private String orderNumber;
    
    /**
     * 用户ID
     */
    private Long userId;
    
    /**
     * 订单总金额
     */
    private BigDecimal totalAmount;
    
    /**
     * 订单状态
     */
    private String status;
    
    /**
     * 订单状态名称
     */
    private String statusName;
    
    /**
     * 收货地址
     */
    private String shippingAddress;
    
    /**
     * 创建时间
     */
    private LocalDateTime createdAt;
    
    /**
     * 更新时间
     */
    private LocalDateTime updatedAt;
    
    /**
     * 订单项列表
     */
    private List<OrderItemDto> orderItems;
    
    /**
     * 订单状态枚举
     */
    public enum OrderStatus {
        /**
         * 待支付
         */
        PENDING("待支付"),
        /**
         * 已支付
         */
        PAID("已支付"),
        /**
         * 已发货
         */
        SHIPPED("已发货"),
        /**
         * 已签收
         */
        DELIVERED("已签收"),
        /**
         * 已取消
         */
        CANCELLED("已取消");
        
        private final String name;
        
        OrderStatus(String name) {
            this.name = name;
        }
        
        public String getName() {
            return name;
        }
    }
}
