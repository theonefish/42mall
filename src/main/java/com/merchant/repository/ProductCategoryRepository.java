package com.merchant.repository;

import com.merchant.entity.ProductCategory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

/**
 * 商品分类数据访问接口
 * 
 * 提供商品分类实体的数据库操作方法
 * 
 * @author Merchant Team
 * @version 1.0.0
 * @since 2024-04-15
 */
@Repository
public interface ProductCategoryRepository extends JpaRepository<ProductCategory, Long> {
    
    /**
     * 根据父分类ID查询子分类
     * 
     * @param parentId 父分类ID
     * @return 子分类列表
     */
    List<ProductCategory> findByParentId(Long parentId);
    
    /**
     * 查询所有启用的分类
     * 
     * @return 启用的分类列表
     */
    List<ProductCategory> findByEnabledTrueOrderBySortOrderAsc();
    
    /**
     * 根据名称查询分类
     * 
     * @param name 分类名称
     * @return 分类对象，如果不存在返回null
     */
    ProductCategory findByName(String name);
    
    /**
     * 检查分类名称是否存在
     * 
     * @param name 分类名称
     * @param id 分类ID（排除自身）
     * @return true-存在，false-不存在
     */
    boolean existsByNameAndIdNot(String name, Long id);
}
