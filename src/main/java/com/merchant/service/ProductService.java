package com.merchant.service;

import com.merchant.entity.Product;
import com.merchant.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 * 商品服务类
 * 
 * 提供商品相关的业务逻辑处理
 * 
 * @author Merchant Team
 * @version 1.0.0
 * @since 2024-04-15
 */
@Service
@Transactional
public class ProductService {
    
    @Autowired
    private ProductRepository productRepository;
    
    /**
     * 获取商品分页列表（所有上架商品）
     * 
     * @param pageable 分页参数
     * @return 商品分页对象
     */
    @Transactional(readOnly = true)
    public Page<Product> getAllProducts(Pageable pageable) {
        return productRepository.findByStatus(Product.ProductStatus.ACTIVE, pageable);
    }
    
    /**
     * 根据分类ID获取商品分页列表
     * 
     * @param categoryId 分类ID
     * @param pageable 分页参数
     * @return 商品分页对象
     */
    @Transactional(readOnly = true)
    public Page<Product> getProductsByCategory(Long categoryId, Pageable pageable) {
        return productRepository.findByCategoryIdAndStatus(categoryId, Product.ProductStatus.ACTIVE, pageable);
    }
    
    /**
     * 根据关键词搜索商品
     * 
     * @param keyword 关键词
     * @param pageable 分页参数
     * @return 商品分页对象
     */
    @Transactional(readOnly = true)
    public Page<Product> searchProducts(String keyword, Pageable pageable) {
        return productRepository.findByNameContaining(keyword, pageable);
    }
    
    /**
     * 根据ID获取商品详情
     * 
     * @param id 商品ID
     * @return 商品对象，如果不存在返回null
     */
    @Transactional(readOnly = true)
    public Product getProductById(Long id) {
        return productRepository.findById(id).orElse(null);
    }
    
    /**
     * 创建新商品
     * 
     * @param product 商品对象
     * @return 创建的商品对象
     */
    public Product createProduct(Product product) {
        return productRepository.save(product);
    }
    
    /**
     * 更新商品信息
     * 
     * @param product 商品对象
     * @return 更新后的商品对象
     */
    public Product updateProduct(Product product) {
        return productRepository.save(product);
    }
    
    /**
     * 删除商品
     * 
     * @param id 商品ID
     */
    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }
    
    /**
     * 上架商品
     * 
     * @param id 商品ID
     * @return 更新后的商品对象
     */
    public Product listProduct(Long id) {
        Product product = productRepository.findById(id).orElseThrow(() -> 
            new IllegalArgumentException("商品不存在"));
        product.setStatus(Product.ProductStatus.ACTIVE);
        return productRepository.save(product);
    }
    
    /**
     * 下架商品
     * 
     * @param id 商品ID
     * @return 更新后的商品对象
     */
    public Product delistProduct(Long id) {
        Product product = productRepository.findById(id).orElseThrow(() -> 
            new IllegalArgumentException("商品不存在"));
        product.setStatus(Product.ProductStatus.INACTIVE);
        return productRepository.save(product);
    }
}
