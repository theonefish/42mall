package com.merchant.service;

import com.merchant.entity.User;
import com.merchant.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 用户服务类
 * 
 * 提供用户相关的业务逻辑处理
 * 
 * @author Merchant Team
 * @version 1.0.0
 * @since 2024-04-15
 */
@Service
@Transactional
public class UserService implements UserDetailsService {
    
    @Autowired
    private UserRepository userRepository;
    
    /**
     * 根据用户名加载用户详情
     * 用于Spring Security认证
     * 
     * @param username 用户名
     * @return 用户详情对象
     * @throws UsernameNotFoundException 用户不存在时抛出异常
     */
    @Override
    @Transactional(readOnly = true)
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("用户不存在: " + username));
        
        return new org.springframework.security.core.userdetails.User(
                user.getUsername(),
                user.getPassword(),
                List.of(new SimpleGrantedAuthority("USER"))
        );
    }
    
    /**
     * 根据用户名查询用户
     * 
     * @param username 用户名
     * @return 用户对象，如果不存在返回null
     */
    @Transactional(readOnly = true)
    public User findByUsername(String username) {
        return userRepository.findByUsername(username).orElse(null);
    }
    
    /**
     * 根据邮箱查询用户
     * 
     * @param email 邮箱
     * @return 用户对象，如果不存在返回null
     */
    @Transactional(readOnly = true)
    public User findByEmail(String email) {
        return userRepository.findByEmail(email).orElse(null);
    }
    
    /**
     * 注册新用户
     * 
     * @param user 用户对象（包含密码）
     * @return 注册成功的用户对象
     */
    public User register(User user) {
        // 检查用户名是否已存在
        if (userRepository.existsByUsername(user.getUsername())) {
            throw new IllegalArgumentException("用户名已存在");
        }
        
        // 检查邮箱是否已存在
        if (userRepository.existsByEmail(user.getEmail())) {
            throw new IllegalArgumentException("邮箱已被注册");
        }
        
        return userRepository.save(user);
    }
    
    /**
     * 更新用户信息
     * 
     * @param user 用户对象
     * @return 更新后的用户对象
     */
    public User update(User user) {
        return userRepository.save(user);
    }
    
    /**
     * 删除用户
     * 
     * @param id 用户ID
     */
    public void delete(Long id) {
        userRepository.deleteById(id);
    }
}
