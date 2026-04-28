package com.merchant.repository;

import com.merchant.entity.OrderItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

/**
 * 订单项数据访问接口
 * 
 * 提供订单项实体的数据库操作方法
 * 
 * @author Merchant Team
 * @version 1.0.0
 * @since 2024-04-15
 */
@Repository
public interface OrderItemRepository extends JpaRepository<OrderItem, Long> {
    
    /**
     * 根据订单ID查询订单项
     * 
     * @param orderId 订单ID
     * @return 订单项列表
     */
    List<OrderItem> findByOrderId(Long orderId);
    
    /**
     * 根据订单ID删除订单项
     * 
     * @param orderId 订单ID
     */
    void deleteByOrderId(Long orderId);
}
