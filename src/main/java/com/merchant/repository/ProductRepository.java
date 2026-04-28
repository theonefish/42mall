package com.merchant.repository;

import com.merchant.entity.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

/**
 * 商品数据访问接口
 * 
 * 提供商品实体的数据库操作方法
 * 
 * @author Merchant Team
 * @version 1.0.0
 * @since 2024-04-15
 */
@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    
    /**
     * 根据商品名称搜索（模糊查询）
     * 
     * @param keyword 关键词
     * @param pageable 分页参数
     * @return 商品分页列表
     */
    Page<Product> findByNameContaining(String keyword, Pageable pageable);
    
    /**
     * 根据分类ID查询商品
     * 
     * @param categoryId 分类ID
     * @param pageable 分页参数
     * @return 商品分页列表
     */
    Page<Product> findByCategoryId(Long categoryId, Pageable pageable);
    
    /**
     * 根据状态查询商品
     * 
     * @param status 商品状态
     * @param pageable 分页参数
     * @return 商品分页列表
     */
    Page<Product> findByStatus(Product.ProductStatus status, Pageable pageable);
    
    /**
     * 查询上架商品
     * 
     * @param pageable 分页参数
     * @return 商品列表
     */
    List<Product> findByStatusOrderByCreatedAtDesc(Product.ProductStatus status);
    
    /**
     * 根据分类ID和状态查询商品
     * 
     * @param categoryId 分类ID
     * @param status 商品状态
     * @param pageable 分页参数
     * @return 商品分页列表
     */
    Page<Product> findByCategoryIdAndStatus(Long categoryId, Product.ProductStatus status, Pageable pageable);
}
