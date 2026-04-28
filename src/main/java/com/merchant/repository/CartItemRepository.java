package com.merchant.repository;

import com.merchant.entity.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

/**
 * 购物车项数据访问接口
 * 
 * 提供购物车项实体的数据库操作方法
 * 
 * @author Merchant Team
 * @version 1.0.0
 * @since 2024-04-15
 */
@Repository
public interface CartItemRepository extends JpaRepository<CartItem, Long> {
    
    /**
     * 根据用户ID查询购物车项
     * 
     * @param userId 用户ID
     * @return 购物车项列表
     */
    List<CartItem> findByUserId(Long userId);
    
    /**
     * 根据用户ID和商品ID查询购物车项
     * 
     * @param userId 用户ID
     * @param productId 商品ID
     * @return 购物车项对象，如果不存在返回null
     */
    CartItem findByUserIdAndProductId(Long userId, Long productId);
    
    /**
     * 根据用户ID删除购物车项
     * 
     * @param userId 用户ID
     */
    void deleteByUserId(Long userId);
    
    /**
     * 根据用户ID和商品ID删除购物车项
     * 
     * @param userId 用户ID
     * @param productId 商品ID
     */
    void deleteByUserIdAndProductId(Long userId, Long productId);
}
