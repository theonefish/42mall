package com.merchant.service;

import com.merchant.entity.Wishlist;
import com.merchant.repository.WishlistRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 心愿清单服务类
 * 
 * 提供心愿清单相关的业务逻辑处理
 * 
 * @author Merchant Team
 * @version 1.0.0
 * @since 2024-04-15
 */
@Service
@Transactional
public class WishlistService {
    
    @Autowired
    private WishlistRepository wishlistRepository;
    
    /**
     * 添加商品到心愿清单
     * 
     * @param userId 用户ID
     * @param productId 商品ID
     * @param productName 商品名称
     * @param productDescription 商品描述
     * @param productImageUrl 商品图片URL
     * @param productPrice 商品价格
     * @return 心愿清单对象
     */
    public Wishlist addToWishlist(Long userId, Long productId, String productName, 
                                   String productDescription, String productImageUrl, Double productPrice) {
        Wishlist existingItem = wishlistRepository.findByUserIdAndProductId(userId, productId);
        
        if (existingItem != null) {
            return existingItem;
        }
        
        Wishlist wishlist = new Wishlist();
        wishlist.setUserId(userId);
        wishlist.setProductId(productId);
        wishlist.setProductName(productName);
        wishlist.setProductDescription(productDescription);
        wishlist.setProductImageUrl(productImageUrl);
        wishlist.setProductPrice(productPrice);
        
        return wishlistRepository.save(wishlist);
    }
    
    /**
     * 从心愿清单移除商品
     * 
     * @param userId 用户ID
     * @param productId 商品ID
     */
    public void removeFromWishlist(Long userId, Long productId) {
        wishlistRepository.deleteByUserIdAndProductId(userId, productId);
    }
    
    /**
     * 获取用户心愿清单分页列表
     * 
     * @param userId 用户ID
     * @param pageable 分页参数
     * @return 心愿清单分页对象
     */
    @Transactional(readOnly = true)
    public Page<Wishlist> getWishlistItems(Long userId, Pageable pageable) {
        return wishlistRepository.findByUserId(userId, pageable);
    }
    
    /**
     * 检查商品是否在心愿清单中
     * 
     * @param userId 用户ID
     * @param productId 商品ID
     * @return 是否在心愿清单中
     */
    @Transactional(readOnly = true)
    public boolean isInWishlist(Long userId, Long productId) {
        return wishlistRepository.findByUserIdAndProductId(userId, productId) != null;
    }
    
    /**
     * 获取用户心愿清单项数量
     * 
     * @param userId 用户ID
     * @return 心愿清单项数量
     */
    @Transactional(readOnly = true)
    public long getWishlistCount(Long userId) {
        return wishlistRepository.findByUserId(userId).size();
    }
}
