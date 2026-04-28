package com.merchant.controller;

import com.merchant.dto.ApiResponse;
import com.merchant.dto.LoginRequest;
import com.merchant.dto.RegisterRequest;
import com.merchant.entity.User;
import com.merchant.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

/**
 * 用户API控制器
 * 
 * 提供用户相关的RESTful API接口
 * 
 * @author Merchant Team
 * @version 1.0.0
 * @since 2024-04-15
 */
@RestController
@RequestMapping("/api/users")
public class UserApiController {
    
    @Autowired
    private UserService userService;
    
    @Autowired
    private PasswordEncoder passwordEncoder;
    
    /**
     * 用户注册
     * 
     * @param request 注册请求
     * @return 注册结果
     */
    @PostMapping("/register")
    public ResponseEntity<ApiResponse<User>> register(@Valid @RequestBody RegisterRequest request) {
        try {
            User user = new User();
            user.setUsername(request.getUsername());
            user.setEmail(request.getEmail());
            user.setPassword(request.getPassword());
            
            User registeredUser = userService.register(user);
            ApiResponse<User> response = ApiResponse.success("注册成功", registeredUser);
            return ResponseEntity.ok(response);
        } catch (IllegalArgumentException e) {
            ApiResponse<User> response = ApiResponse.failure(e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }
    
    /**
     * 用户登录
     * 
     * @param request 登录请求
     * @return 登录结果
     */
    @PostMapping("/login")
    public ResponseEntity<ApiResponse<User>> login(@Valid @RequestBody LoginRequest request) {
        User user = userService.findByUsername(request.getUsername());
        if (user == null) {
            ApiResponse<User> response = ApiResponse.failure("用户名或密码错误");
            return ResponseEntity.badRequest().body(response);
        }
        
        // 验证密码
        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            ApiResponse<User> response = ApiResponse.failure("用户名或密码错误");
            return ResponseEntity.badRequest().body(response);
        }
        
        ApiResponse<User> response = ApiResponse.success("登录成功", user);
        return ResponseEntity.ok(response);
    }
    
    /**
     * 获取当前用户信息
     * 
     * @param authentication 认证信息
     * @return 用户信息
     */
    @GetMapping("/profile")
    public ResponseEntity<ApiResponse<User>> getProfile(Authentication authentication) {
        String username = authentication.getName();
        User user = userService.findByUsername(username);
        if (user == null) {
            ApiResponse<User> response = ApiResponse.failure("用户不存在");
            return ResponseEntity.notFound().build();
        }
        ApiResponse<User> response = ApiResponse.success("获取用户信息成功", user);
        return ResponseEntity.ok(response);
    }
    
    /**
     * 更新用户信息
     * 
     * @param user 用户对象
     * @param authentication 认证信息
     * @return 更新结果
     */
    @PutMapping("/profile")
    public ResponseEntity<ApiResponse<User>> updateProfile(
            @RequestBody User user,
            Authentication authentication) {
        String username = authentication.getName();
        User existingUser = userService.findByUsername(username);
        if (existingUser == null) {
            ApiResponse<User> response = ApiResponse.failure("用户不存在");
            return ResponseEntity.notFound().build();
        }
        
        // 更新用户信息
        existingUser.setEmail(user.getEmail());
        existingUser.setPhone(user.getPhone());
        existingUser.setAvatarUrl(user.getAvatarUrl());
        
        User updatedUser = userService.update(existingUser);
        ApiResponse<User> response = ApiResponse.success("更新用户信息成功", updatedUser);
        return ResponseEntity.ok(response);
    }
}
