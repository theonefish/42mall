package com.merchant.service;

import com.merchant.entity.Order;
import com.merchant.entity.Product;
import com.merchant.entity.Order.OrderStatus;
import com.merchant.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

/**
 * 订单服务类
 * 
 * 提供订单相关的业务逻辑处理
 * 
 * @author Merchant Team
 * @version 1.0.0
 * @since 2024-04-15
 */
@Service
@Transactional
public class OrderService {
    
    @Autowired
    private OrderRepository orderRepository;
    
    @Autowired
    private ProductService productService;
    
    /**
     * 创建新订单
     * 
     * @param order 订单对象
     * @return 创建的订单对象
     */
    public Order createOrder(Order order) {
        if (order.getOrderNumber() == null) {
            order.setOrderNumber("ORD" + UUID.randomUUID().toString().replace("-", "").substring(0, 16).toUpperCase());
        }
        return orderRepository.save(order);
    }
    
    /**
     * 从购物车创建订单
     * 
     * @param productId 商品ID
     * @param quantity 数量
     * @param shippingAddress 收货地址
     * @param userId 用户ID
     * @return 创建的订单对象
     */
    @Transactional
    public Order createOrderFromCart(Long productId, Integer quantity, String shippingAddress, Long userId) {
        Product product = productService.getProductById(productId);
        if (product == null) {
            throw new IllegalArgumentException("商品不存在");
        }
        
        Order order = new Order();
        order.setUserId(userId);
        order.setProductName(product.getName());
        order.setProductDescription(product.getDescription());
        order.setProductImageUrl(product.getImageUrl());
        order.setProductQuantity(quantity);
        order.setTotalAmount(product.getPrice().multiply(new BigDecimal(quantity)));
        order.setShippingAddress(shippingAddress);
        order.setStatus(OrderStatus.PENDING);
        
        return createOrder(order);
    }
    
    /**
     * 获取用户订单分页列表
     * 
     * @param userId 用户ID
     * @param pageable 分页参数
     * @return 订单分页对象
     */
    @Transactional(readOnly = true)
    public Page<Order> getUserOrders(Long userId, Pageable pageable) {
        return orderRepository.findByUserId(userId, pageable);
    }
    
    /**
     * 获取用户订单列表（按状态）
     * 
     * @param userId 用户ID
     * @param status 订单状态
     * @return 订单列表
     */
    @Transactional(readOnly = true)
    public List<Order> getUserOrdersByStatus(Long userId, Order.OrderStatus status) {
        return orderRepository.findByUserIdAndStatus(userId, status);
    }
    
    /**
     * 根据ID获取订单详情
     * 
     * @param id 订单ID
     * @return 订单对象，如果不存在返回null
     */
    @Transactional(readOnly = true)
    public Order getOrderById(Long id) {
        return orderRepository.findById(id).orElse(null);
    }
    
    /**
     * 根据订单编号获取订单详情
     * 
     * @param orderNumber 订单编号
     * @return 订单对象，如果不存在返回null
     */
    @Transactional(readOnly = true)
    public Order getOrderbyOrderNumber(String orderNumber) {
        return orderRepository.findByOrderNumber(orderNumber);
    }
    
    /**
     * 更新订单状态
     * 
     * @param id 订单ID
     * @param status 新状态
     * @return 更新后的订单对象
     */
    public Order updateOrderStatus(Long id, Order.OrderStatus status) {
        Order order = orderRepository.findById(id).orElseThrow(() -> 
            new IllegalArgumentException("订单不存在"));
        order.setStatus(status);
        return orderRepository.save(order);
    }
    
    /**
     * 取消订单
     * 
     * @param id 订单ID
     * @return 更新后的订单对象
     */
    public Order cancelOrder(Long id) {
        return updateOrderStatus(id, Order.OrderStatus.CANCELLED);
    }
    
    /**
     * 获取用户所有订单（按创建时间倒序）
     * 
     * @param userId 用户ID
     * @return 订单列表
     */
    @Transactional(readOnly = true)
    public List<Order> getUserAllOrders(Long userId) {
        return orderRepository.findByUserIdOrderByCreatedAtDesc(userId);
    }
}
