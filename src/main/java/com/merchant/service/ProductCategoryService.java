package com.merchant.service;

import com.merchant.entity.ProductCategory;
import com.merchant.repository.ProductCategoryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

/**
 * 商品分类服务类
 * 
 * 提供商品分类相关的业务逻辑处理
 * 
 * @author Merchant Team
 * @version 1.0.0
 * @since 2024-04-15
 */
@Service
@Transactional
public class ProductCategoryService {
    
    @Autowired
    private ProductCategoryRepository categoryRepository;
    
    /**
     * 获取所有启用的分类
     * 
     * @return 启用的分类列表
     */
    @Transactional(readOnly = true)
    public List<ProductCategory> getAllEnabledCategories() {
        return categoryRepository.findByEnabledTrueOrderBySortOrderAsc();
    }
    
    /**
     * 根据父分类ID获取子分类
     * 
     * @param parentId 父分类ID
     * @return 子分类列表
     */
    @Transactional(readOnly = true)
    public List<ProductCategory> getCategoriesByParentId(Long parentId) {
        return categoryRepository.findByParentId(parentId);
    }
    
    /**
     * 获取所有分类
     * 
     * @return 分类列表
     */
    @Transactional(readOnly = true)
    public List<ProductCategory> getAllCategories() {
        return categoryRepository.findAll();
    }
    
    /**
     * 根据ID获取分类
     * 
     * @param id 分类ID
     * @return 分类对象，如果不存在返回null
     */
    @Transactional(readOnly = true)
    public ProductCategory getCategoryById(Long id) {
        return categoryRepository.findById(id).orElse(null);
    }
    
    /**
     * 创建新分类
     * 
     * @param category 分类对象
     * @return 创建的分类对象
     */
    public ProductCategory createCategory(ProductCategory category) {
        return categoryRepository.save(category);
    }
    
    /**
     * 更新分类信息
     * 
     * @param category 分类对象
     * @return 更新后的分类对象
     */
    public ProductCategory updateCategory(ProductCategory category) {
        return categoryRepository.save(category);
    }
    
    /**
     * 删除分类
     * 
     * @param id 分类ID
     */
    public void deleteCategory(Long id) {
        categoryRepository.deleteById(id);
    }
    
    /**
     * 启用分类
     * 
     * @param id 分类ID
     * @return 更新后的分类对象
     */
    public ProductCategory enableCategory(Long id) {
        ProductCategory category = categoryRepository.findById(id).orElseThrow(() -> 
            new IllegalArgumentException("分类不存在"));
        category.setEnabled(true);
        return categoryRepository.save(category);
    }
    
    /**
     * 禁用分类
     * 
     * @param id 分类ID
     * @return 更新后的分类对象
     */
    public ProductCategory disableCategory(Long id) {
        ProductCategory category = categoryRepository.findById(id).orElseThrow(() -> 
            new IllegalArgumentException("分类不存在"));
        category.setEnabled(false);
        return categoryRepository.save(category);
    }
}
