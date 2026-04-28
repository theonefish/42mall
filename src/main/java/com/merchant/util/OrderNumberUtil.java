package com.merchant.util;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

/**
 * 订单编号生成工具类
 * 
 * 提供订单编号的生成逻辑
 * 
 * @author Merchant Team
 * @version 1.0.0
 * @since 2024-04-15
 */
public class OrderNumberUtil {
    
    /**
     * 订单编号前缀
     */
    private static final String ORDER_PREFIX = "ORD";
    
    /**
     * 日期格式化器
     */
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyyMMddHHmmss");
    
    /**
     * 生成订单编号
     * 
     * 格式: ORD + 日期时间(14位) + UUID(16位)
     * 示例: ORD20240415103045ABCD1234EFGH5678
     * 
     * @return 订单编号
     */
    public static String generateOrderNumber() {
        // 获取当前时间
        String timestamp = LocalDateTime.now().format(DATE_FORMATTER);
        
        // 生成UUID并截取16位
        String uuid = UUID.randomUUID().toString().replace("-", "").substring(0, 16).toUpperCase();
        
        // 组合订单编号
        return ORDER_PREFIX + timestamp + uuid;
    }
    
    /**
     * 验证订单编号格式
     * 
     * @param orderNumber 订单编号
     * @return true-格式正确，false-格式错误
     */
    public static boolean validateOrderNumber(String orderNumber) {
        if (orderNumber == null || orderNumber.isEmpty()) {
            return false;
        }
        
        // 检查是否以ORD开头
        if (!orderNumber.startsWith(ORDER_PREFIX)) {
            return false;
        }
        
        // 检查长度是否正确
        if (orderNumber.length() != ORDER_PREFIX.length() + 14 + 16) {
            return false;
        }
        
        return true;
    }
    
    /**
     * 从订单编号中提取时间
     * 
     * @param orderNumber 订单编号
     * @return 时间字符串，格式: yyyyMMddHHmmss
     */
    public static String extractTimestamp(String orderNumber) {
        if (orderNumber == null || orderNumber.length() < ORDER_PREFIX.length() + 14) {
            return null;
        }
        
        return orderNumber.substring(ORDER_PREFIX.length(), ORDER_PREFIX.length() + 14);
    }
    
    /**
     * 从订单编号中提取UUID
     * 
     * @param orderNumber 订单编号
     * @return UUID字符串
     */
    public static String extractUuid(String orderNumber) {
        if (orderNumber == null || orderNumber.length() < ORDER_PREFIX.length() + 14 + 16) {
            return null;
        }
        
        return orderNumber.substring(ORDER_PREFIX.length() + 14);
    }
}
