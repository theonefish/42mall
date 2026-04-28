package com.merchant.controller;

import com.merchant.dto.ApiResponse;
import com.merchant.entity.Order;
import com.merchant.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 订单API控制器
 * 
 * 提供订单相关的RESTful API接口
 * 
 * @author Merchant Team
 * @version 1.0.0
 * @since 2024-04-15
 */
@RestController
@RequestMapping("/api/orders")
public class OrderApiController {
    
    @Autowired
    private OrderService orderService;
    
    /**
     * 创建新订单
     * 
     * @param order 订单对象
     * @param authentication 认证信息
     * @return 创建的订单
     */
    @PostMapping
    public ResponseEntity<ApiResponse<Order>> createOrder(
            @RequestBody Order order,
            Authentication authentication) {
        String username = authentication.getName();
        order.setUserId(Long.valueOf(username));
        
        Order createdOrder = orderService.createOrder(order);
        ApiResponse<Order> response = ApiResponse.success("创建订单成功", createdOrder);
        return ResponseEntity.ok(response);
    }
    
    /**
     * 获取用户订单分页列表
     * 
     * @param pageable 分页参数
     * @param authentication 认证信息
     * @return 订单分页列表
     */
    @GetMapping
    public ResponseEntity<ApiResponse<Page<Order>>> getUserOrders(
            Pageable pageable,
            Authentication authentication) {
        String username = authentication.getName();
        Long userId = Long.valueOf(username);
        
        Page<Order> orders = orderService.getUserOrders(userId, pageable);
        ApiResponse<Page<Order>> response = ApiResponse.success("获取订单列表成功", orders);
        return ResponseEntity.ok(response);
    }
    
    /**
     * 根据订单编号获取订单详情
     * 
     * @param orderNumber 订单编号
     * @return 订单详情
     */
    @GetMapping("/{orderNumber}")
    public ResponseEntity<ApiResponse<Order>> getOrderbyOrderNumber(@PathVariable String orderNumber) {
        Order order = orderService.getOrderbyOrderNumber(orderNumber);
        if (order == null) {
            ApiResponse<Order> response = ApiResponse.failure("订单不存在");
            return ResponseEntity.notFound().build();
        }
        ApiResponse<Order> response = ApiResponse.success("获取订单详情成功", order);
        return ResponseEntity.ok(response);
    }
    
    /**
     * 更新订单状态
     * 
     * @param id 订单ID
     * @param status 订单状态
     * @return 更新后的订单
     */
    @PatchMapping("/{id}/status")
    public ResponseEntity<ApiResponse<Order>> updateOrderStatus(
            @PathVariable Long id,
            @RequestParam Order.OrderStatus status) {
        Order updatedOrder = orderService.updateOrderStatus(id, status);
        ApiResponse<Order> response = ApiResponse.success("更新订单状态成功", updatedOrder);
        return ResponseEntity.ok(response);
    }
    
    /**
     * 取消订单
     * 
     * @param id 订单ID
     * @return 取消后的订单
     */
    @PostMapping("/{id}/cancel")
    public ResponseEntity<ApiResponse<Order>> cancelOrder(@PathVariable Long id) {
        Order cancelledOrder = orderService.cancelOrder(id);
        ApiResponse<Order> response = ApiResponse.success("取消订单成功", cancelledOrder);
        return ResponseEntity.ok(response);
    }
    
    /**
     * 获取用户所有订单（按创建时间倒序）
     * 
     * @param authentication 认证信息
     * @return 订单列表
     */
    @GetMapping("/all")
    public ResponseEntity<ApiResponse<List<Order>>> getUserAllOrders(
            Authentication authentication) {
        String username = authentication.getName();
        Long userId = Long.valueOf(username);
        
        List<Order> orders = orderService.getUserAllOrders(userId);
        ApiResponse<List<Order>> response = ApiResponse.success("获取订单列表成功", orders);
        return ResponseEntity.ok(response);
    }
    
    /**
     * 从购物车创建订单
     * 
     * @param productId 商品ID
     * @param quantity 数量
     * @param shippingAddress 收货地址
     * @param authentication 认证信息
     * @return 创建的订单
     */
    @PostMapping("/from-cart")
    public ResponseEntity<ApiResponse<Order>> createOrderFromCart(
            @RequestParam Long productId,
            @RequestParam(defaultValue = "1") Integer quantity,
            @RequestParam String shippingAddress,
            Authentication authentication) {
        String username = authentication.getName();
        Long userId = Long.valueOf(username);
        
        Order order = orderService.createOrderFromCart(productId, quantity, shippingAddress, userId);
        ApiResponse<Order> response = ApiResponse.success("创建订单成功", order);
        return ResponseEntity.ok(response);
    }
}
