package com.merchant.repository;

import com.merchant.entity.Order;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

/**
 * 订单数据访问接口
 * 
 * 提供订单实体的数据库操作方法
 * 
 * @author Merchant Team
 * @version 1.0.0
 * @since 2024-04-15
 */
@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {
    
    /**
     * 根据订单编号查询订单
     * 
     * @param orderNumber 订单编号
     * @return 订单对象，如果不存在返回null
     */
    Order findByOrderNumber(String orderNumber);
    
    /**
     * 根据用户ID查询订单
     * 
     * @param userId 用户ID
     * @param pageable 分页参数
     * @return 订单分页列表
     */
    Page<Order> findByUserId(Long userId, Pageable pageable);
    
    /**
     * 根据用户ID和状态查询订单
     * 
     * @param userId 用户ID
     * @param status 订单状态
     * @return 订单列表
     */
    List<Order> findByUserIdAndStatus(Long userId, Order.OrderStatus status);
    
    /**
     * 根据用户ID查询所有订单（按创建时间倒序）
     * 
     * @param userId 用户ID
     * @return 订单列表
     */
    List<Order> findByUserIdOrderByCreatedAtDesc(Long userId);
}
