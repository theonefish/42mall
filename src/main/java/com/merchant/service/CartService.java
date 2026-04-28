package com.merchant.service;

import com.merchant.entity.Cart;
import com.merchant.repository.CartRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 购物车服务类
 * 
 * 提供购物车相关的业务逻辑处理
 * 
 * @author Merchant Team
 * @version 1.0.0
 * @since 2024-04-15
 */
@Service
@Transactional
public class CartService {
    
    @Autowired
    private CartRepository cartRepository;
    
    @Autowired
    private ProductService productService;
    
    /**
     * 获取用户购物车列表（分页）
     * 
     * @param userId 用户ID
     * @param pageable 分页参数
     * @return 购物车分页对象
     */
    @Transactional(readOnly = true)
    public Page<Cart> getCartItems(Long userId, Pageable pageable) {
        return cartRepository.findByUserId(userId, pageable);
    }
    
    /**
     * 添加商品到购物车
     * 
     * @param userId 用户ID
     * @param productId 商品ID
     * @param quantity 数量
     * @return 购物车项
     */
    public Cart addToCart(Long userId, Long productId, Integer quantity) {
        Cart existingCart = cartRepository.findByUserIdAndProductId(userId, productId);
        
        if (existingCart != null) {
            existingCart.setQuantity(existingCart.getQuantity() + quantity);
            return cartRepository.save(existingCart);
        }
        
        Cart cart = new Cart();
        cart.setUserId(userId);
        cart.setProductId(productId);
        cart.setQuantity(quantity);
        
        // 获取商品信息
        var product = productService.getProductById(productId);
        if (product != null) {
            cart.setProductName(product.getName());
            cart.setProductImage(product.getImageUrl());
            cart.setPrice(product.getPrice().doubleValue());
            cart.setSku("默认规格");
        }
        
        return cartRepository.save(cart);
    }
    
    /**
     * 更新购物车项数量
     * 
     * @param userId 用户ID
     * @param productId 商品ID
     * @param quantity 新数量
     * @return 更新后的购物车项
     */
    public Cart updateQuantity(Long userId, Long productId, Integer quantity) {
        Cart cart = cartRepository.findByUserIdAndProductId(userId, productId);
        
        if (cart == null) {
            throw new IllegalArgumentException("购物车项不存在");
        }
        
        if (quantity <= 0) {
            removeFromCart(userId, productId);
            return null;
        }
        
        cart.setQuantity(quantity);
        return cartRepository.save(cart);
    }
    
    /**
     * 从购物车中移除商品
     * 
     * @param userId 用户ID
     * @param productId 商品ID
     */
    public void removeFromCart(Long userId, Long productId) {
        cartRepository.deleteByUserIdAndProductId(userId, productId);
    }
    
    /**
     * 获取用户购物车总数
     * 
     * @param userId 用户ID
     * @return 购物车商品总数
     */
    @Transactional(readOnly = true)
    public int getCartTotalCount(Long userId) {
        List<Cart> cartItems = cartRepository.findByUserId(userId);
        return cartItems.stream().mapToInt(Cart::getQuantity).sum();
    }
    
    /**
     * 获取用户购物车总价
     * 
     * @param userId 用户ID
     * @return 购物车总价
     */
    @Transactional(readOnly = true)
    public Double getCartTotalPrice(Long userId) {
        List<Cart> cartItems = cartRepository.findByUserId(userId);
        return cartItems.stream()
                .mapToDouble(item -> item.getPrice() * item.getQuantity())
                .sum();
    }
}
