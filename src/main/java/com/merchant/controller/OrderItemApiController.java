package com.merchant.controller;

import com.merchant.dto.ApiResponse;
import com.merchant.entity.OrderItem;
import com.merchant.service.OrderItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 订单项API控制器
 * 
 * 提供订单项相关的RESTful API接口
 * 
 * @author Merchant Team
 * @version 1.0.0
 * @since 2024-04-15
 */
@RestController
@RequestMapping("/api/order-items")
public class OrderItemApiController {
    
    @Autowired
    private OrderItemService orderItemService;
    
    /**
     * 获取订单项列表
     * 
     * @param orderId 订单ID
     * @return 订单项列表
     */
    @GetMapping
    public ResponseEntity<ApiResponse<List<OrderItem>>> getOrderItems(@RequestParam Long orderId) {
        List<OrderItem> orderItems = orderItemService.getOrderItemsByOrderId(orderId);
        ApiResponse<List<OrderItem>> response = ApiResponse.success("获取订单项成功", orderItems);
        return ResponseEntity.ok(response);
    }
    
    /**
     * 批量创建订单项
     * 
     * @param orderItems 订单项列表
     * @return 创建的订单项列表
     */
    @PostMapping
    public ResponseEntity<ApiResponse<List<OrderItem>>> createOrderItems(@RequestBody List<OrderItem> orderItems) {
        List<OrderItem> createdOrderItems = orderItemService.createOrderItems(orderItems);
        ApiResponse<List<OrderItem>> response = ApiResponse.success("创建订单项成功", createdOrderItems);
        return ResponseEntity.ok(response);
    }
    
    /**
     * 批量删除订单项
     * 
     * @param orderId 订单ID
     * @return 删除结果
     */
    @DeleteMapping
    public ResponseEntity<ApiResponse<Void>> deleteOrderItems(@RequestParam Long orderId) {
        orderItemService.deleteOrderItemsByOrderId(orderId);
        ApiResponse<Void> response = ApiResponse.success("删除订单项成功", null);
        return ResponseEntity.ok(response);
    }
}
