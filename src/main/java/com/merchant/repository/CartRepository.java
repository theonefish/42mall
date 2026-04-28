package com.merchant.repository;

import com.merchant.entity.Cart;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 购物车数据访问接口
 * 
 * 提供购物车相关的数据库操作
 * 
 * @author Merchant Team
 * @version 1.0.0
 * @since 2024-04-15
 */
@Repository
public interface CartRepository extends JpaRepository<Cart, Long> {
    
    /**
     * 根据用户ID查询购物车列表（分页）
     * 
     * @param userId 用户ID
     * @param pageable 分页参数
     * @return 购物车分页列表
     */
    Page<Cart> findByUserId(Long userId, Pageable pageable);
    
    /**
     * 根据用户ID和商品ID查询购物车项
     * 
     * @param userId 用户ID
     * @param productId 商品ID
     * @return 购物车项，如果不存在返回null
     */
    Cart findByUserIdAndProductId(Long userId, Long productId);
    
    /**
     * 根据用户ID删除购物车项
     * 
     * @param userId 用户ID
     * @param productId 商品ID
     */
    void deleteByUserIdAndProductId(Long userId, Long productId);
    
    /**
     * 根据用户ID查询所有购物车项
     * 
     * @param userId 用户ID
     * @return 购物车列表
     */
    List<Cart> findByUserId(Long userId);
}
