package com.merchant.controller;

import com.merchant.dto.ApiResponse;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * API基础控制器
 * 
 * 提供API基础功能
 * 
 * @author Merchant Team
 * @version 1.0.0
 * @since 2024-04-15
 */
@RestController
@RequestMapping("/api")
public class ApiController {
    
    /**
     * API健康检查
     * 
     * @return 健康状态
     */
    @GetMapping("/health")
    public ResponseEntity<ApiResponse<String>> health() {
        ApiResponse<String> response = ApiResponse.success("OK");
        return ResponseEntity.ok(response);
    }
    
    /**
     * API版本信息
     * 
     * @return 版本信息
     */
    @GetMapping("/version")
    public ResponseEntity<ApiResponse<String>> version() {
        ApiResponse<String> response = ApiResponse.success("1.0.0");
        return ResponseEntity.ok(response);
    }
}
