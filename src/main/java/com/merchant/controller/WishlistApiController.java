package com.merchant.controller;

import com.merchant.dto.ApiResponse;
import com.merchant.entity.Wishlist;
import com.merchant.service.WishlistService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

/**
 * 心愿清单API控制器
 * 
 * 提供心愿清单相关的RESTful API接口
 * 
 * @author Merchant Team
 * @version 1.0.0
 * @since 2024-04-15
 */
@RestController
@RequestMapping("/api/wishlist")
public class WishlistApiController {
    
    @Autowired
    private WishlistService wishlistService;
    
    /**
     * 添加商品到心愿清单
     * 
     * @param productId 商品ID
     * @param productName 商品名称
     * @param productDescription 商品描述
     * @param productImageUrl 商品图片URL
     * @param productPrice 商品价格
     * @param authentication 认证信息
     * @return 心愿清单对象
     */
    @PostMapping("/add")
    public ResponseEntity<ApiResponse<Wishlist>> addToWishlist(
            @RequestParam Long productId,
            @RequestParam String productName,
            @RequestParam(required = false) String productDescription,
            @RequestParam(required = false) String productImageUrl,
            @RequestParam(required = false) Double productPrice,
            Authentication authentication) {
        String username = authentication.getName();
        Long userId = Long.valueOf(username);
        
        Wishlist wishlistItem = wishlistService.addToWishlist(
            userId, productId, productName, productDescription, productImageUrl, productPrice
        );
        
        ApiResponse<Wishlist> response = ApiResponse.success("添加到心愿清单成功", wishlistItem);
        return ResponseEntity.ok(response);
    }
    
    /**
     * 从心愿清单移除商品
     * 
     * @param productId 商品ID
     * @param authentication 认证信息
     * @return 移除结果
     */
    @PostMapping("/remove")
    public ResponseEntity<ApiResponse<Void>> removeFromWishlist(
            @RequestParam Long productId,
            Authentication authentication) {
        String username = authentication.getName();
        Long userId = Long.valueOf(username);
        
        wishlistService.removeFromWishlist(userId, productId);
        
        ApiResponse<Void> response = ApiResponse.success("从心愿清单移除成功", null);
        return ResponseEntity.ok(response);
    }
    
    /**
     * 获取用户心愿清单分页列表
     * 
     * @param pageable 分页参数
     * @param authentication 认证信息
     * @return 心愿清单分页列表
     */
    @GetMapping
    public ResponseEntity<ApiResponse<Page<Wishlist>>> getWishlistItems(
            Pageable pageable,
            Authentication authentication) {
        String username = authentication.getName();
        Long userId = Long.valueOf(username);
        
        Page<Wishlist> wishlistItems = wishlistService.getWishlistItems(userId, pageable);
        ApiResponse<Page<Wishlist>> response = ApiResponse.success("获取心愿清单成功", wishlistItems);
        return ResponseEntity.ok(response);
    }
    
    /**
     * 检查商品是否在心愿清单中
     * 
     * @param productId 商品ID
     * @param authentication 认证信息
     * @return 是否在心愿清单中
     */
    @GetMapping("/check")
    public ResponseEntity<ApiResponse<Boolean>> isInWishlist(
            @RequestParam Long productId,
            Authentication authentication) {
        String username = authentication.getName();
        Long userId = Long.valueOf(username);
        
        boolean isInWishlist = wishlistService.isInWishlist(userId, productId);
        ApiResponse<Boolean> response = ApiResponse.success("检查成功", isInWishlist);
        return ResponseEntity.ok(response);
    }
    
    /**
     * 获取用户心愿清单项数量
     * 
     * @param authentication 认证信息
     * @return 心愿清单项数量
     */
    @GetMapping("/count")
    public ResponseEntity<ApiResponse<Long>> getWishlistCount(Authentication authentication) {
        String username = authentication.getName();
        Long userId = Long.valueOf(username);
        
        long count = wishlistService.getWishlistCount(userId);
        ApiResponse<Long> response = ApiResponse.success("获取数量成功", count);
        return ResponseEntity.ok(response);
    }
}
