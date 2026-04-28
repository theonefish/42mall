package com.merchant.repository;

import com.merchant.entity.Wishlist;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * 心愿清单仓储接口
 * 
 * 提供心愿清单相关的数据库操作
 * 
 * @author Merchant Team
 * @version 1.0.0
 * @since 2024-04-15
 */
@Repository
public interface WishlistRepository extends JpaRepository<Wishlist, Long> {
    
    /**
     * 根据用户ID获取心愿清单分页列表
     * 
     * @param userId 用户ID
     * @param pageable 分页参数
     * @return 心愿清单分页对象
     */
    Page<Wishlist> findByUserId(Long userId, Pageable pageable);
    
    /**
     * 根据用户ID和商品ID查找心愿清单项
     * 
     * @param userId 用户ID
     * @param productId 商品ID
     * @return 心愿清单对象，如果不存在返回null
     */
    Wishlist findByUserIdAndProductId(Long userId, Long productId);
    
    /**
     * 根据用户ID删除心愿清单项
     * 
     * @param userId 用户ID
     * @param productId 商品ID
     */
    void deleteByUserIdAndProductId(Long userId, Long productId);
    
    /**
     * 根据用户ID获取所有心愿清单项
     * 
     * @param userId 用户ID
     * @return 心愿清单列表
     */
    List<Wishlist> findByUserId(Long userId);
}
