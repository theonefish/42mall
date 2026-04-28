package com.merchant.repository;

import com.merchant.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

/**
 * 用户数据访问接口
 * 
 * 提供用户实体的数据库操作方法
 * 
 * @author Merchant Team
 * @version 1.0.0
 * @since 2024-04-15
 */
@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    
    /**
     * 根据用户名查询用户
     * 
     * @param username 用户名
     * @return 用户对象，如果不存在返回null
     */
    Optional<User> findByUsername(String username);
    
    /**
     * 根据邮箱查询用户
     * 
     * @param email 邮箱
     * @return 用户对象，如果不存在返回null
     */
    Optional<User> findByEmail(String email);
    
    /**
     * 根据手机号查询用户
     * 
     * @param phone 手机号
     * @return 用户对象，如果不存在返回null
     */
    Optional<User> findByPhone(String phone);
    
    /**
     * 检查用户名是否存在
     * 
     * @param username 用户名
     * @return true-存在，false-不存在
     */
    boolean existsByUsername(String username);
    
    /**
     * 检查邮箱是否存在
     * 
     * @param email 邮箱
     * @return true-存在，false-不存在
     */
    boolean existsByEmail(String email);
}
