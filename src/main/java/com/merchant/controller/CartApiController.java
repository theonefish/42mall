package com.merchant.controller;

import com.merchant.dto.ApiResponse;
import com.merchant.entity.Cart;
import com.merchant.service.CartService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

/**
 * 购物车API控制器
 * 
 * 提供购物车相关的RESTful API接口
 * 
 * @author Merchant Team
 * @version 1.0.0
 * @since 2024-04-15
 */
@RestController
@RequestMapping("/api/cart")
public class CartApiController {
    
    @Autowired
    private CartService cartService;
    
    /**
     * 获取当前用户购物车列表
     * 
     * @param pageable 分页参数
     * @return 购物车分页列表
     */
    @GetMapping
    public ResponseEntity<ApiResponse<Page<Cart>>> getCartItems(Pageable pageable) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        Long userId = Long.parseLong(authentication.getName());
        
        Page<Cart> cartItems = cartService.getCartItems(userId, pageable);
        Page<Cart> responseMap = cartService.getCartItems(userId, pageable);
        
        ApiResponse<Page<Cart>> response = ApiResponse.success("获取购物车列表成功", responseMap);
        return ResponseEntity.ok(response);
    }
    
    /**
     * 添加商品到购物车
     * 
     * @param productId 商品ID
     * @param quantity 数量
     * @return 购物车项
     */
    @PostMapping("/add")
    public ResponseEntity<ApiResponse<Cart>> addToCart(
            @RequestParam Long productId,
            @RequestParam(defaultValue = "1") Integer quantity) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        Long userId = Long.parseLong(authentication.getName());
        
        Cart cartItem = cartService.addToCart(userId, productId, quantity);
        ApiResponse<Cart> response = ApiResponse.success("添加到购物车成功", cartItem);
        return ResponseEntity.ok(response);
    }
    
    /**
     * 更新购物车项数量
     * 
     * @param productId 商品ID
     * @param quantity 新数量
     * @return 更新后的购物车项
     */
    @PutMapping("/{productId}")
    public ResponseEntity<ApiResponse<Cart>> updateQuantity(
            @PathVariable Long productId,
            @RequestParam Integer quantity) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        Long userId = Long.parseLong(authentication.getName());
        
        Cart cartItem = cartService.updateQuantity(userId, productId, quantity);
        if (cartItem == null) {
            ApiResponse<Cart> response = ApiResponse.success("商品已从购物车移除", null);
            return ResponseEntity.ok(response);
        }
        
        ApiResponse<Cart> response = ApiResponse.success("更新购物车成功", cartItem);
        return ResponseEntity.ok(response);
    }
    
    /**
     * 从购物车中移除商品
     * 
     * @param productId 商品ID
     * @return 删除结果
     */
    @DeleteMapping("/{productId}")
    public ResponseEntity<ApiResponse<Void>> removeFromCart(@PathVariable Long productId) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        Long userId = Long.parseLong(authentication.getName());
        
        cartService.removeFromCart(userId, productId);
        ApiResponse<Void> response = ApiResponse.success("从购物车移除成功", null);
        return ResponseEntity.ok(response);
    }
}
