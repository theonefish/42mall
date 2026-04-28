package com.merchant.service;

import com.merchant.entity.OrderItem;
import com.merchant.repository.OrderItemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 订单项服务类
 * 
 * 提供订单项相关的业务逻辑处理
 * 
 * @author Merchant Team
 * @version 1.0.0
 * @since 2024-04-15
 */
@Service
@Transactional
public class OrderItemService {
    
    @Autowired
    private OrderItemRepository orderItemRepository;
    
    /**
     * 根据订单ID获取订单项列表
     * 
     * @param orderId 订单ID
     * @return 订单项列表
     */
    @Transactional(readOnly = true)
    public List<OrderItem> getOrderItemsByOrderId(Long orderId) {
        return orderItemRepository.findByOrderId(orderId);
    }
    
    /**
     * 创建订单项
     * 
     * @param orderItem 订单项对象
     * @return 创建的订单项对象
     */
    public OrderItem createOrderItem(OrderItem orderItem) {
        return orderItemRepository.save(orderItem);
    }
    
    /**
     * 批量创建订单项
     * 
     * @param orderItems 订单项列表
     * @return 创建的订单项列表
     */
    public List<OrderItem> createOrderItems(List<OrderItem> orderItems) {
        return orderItemRepository.saveAll(orderItems);
    }
    
    /**
     * 删除订单项
     * 
     * @param id 订单项ID
     */
    public void deleteOrderItem(Long id) {
        orderItemRepository.deleteById(id);
    }
    
    /**
     * 根据订单ID删除订单项
     * 
     * @param orderId 订单ID
     */
    public void deleteOrderItemsByOrderId(Long orderId) {
        orderItemRepository.deleteByOrderId(orderId);
    }
}
