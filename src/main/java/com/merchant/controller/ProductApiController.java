package com.merchant.controller;

import com.merchant.dto.ApiResponse;
import com.merchant.entity.Product;
import com.merchant.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.stream.Collectors;

/**
 * 商品API控制器
 * 
 * 提供商品相关的RESTful API接口
 * 
 * @author Merchant Team
 * @version 1.0.0
 * @since 2024-04-15
 */
@RestController
@RequestMapping("/api/products")
public class ProductApiController {
    
    @Autowired
    private ProductService productService;
    
    /**
     * 获取商品列表（分页）
     * 
     * @param pageable 分页参数
     * @param categoryId 分类ID（可选）
     * @param keyword 搜索关键词（可选）
     * @return 商品分页列表
     */
    @GetMapping
    public ResponseEntity<ApiResponse<Page<Product>>> getProducts(
            Pageable pageable,
            @RequestParam(required = false) Long categoryId,
            @RequestParam(required = false) String keyword) {
        Page<Product> products;
        
        if (keyword != null && !keyword.trim().isEmpty()) {
            products = productService.searchProducts(keyword, pageable);
        } else if (categoryId != null) {
            products = productService.getProductsByCategory(categoryId, pageable);
        } else {
            products = productService.getAllProducts(pageable);
        }
        
        Page<Product> responseProducts = products.map(product -> {
            product.setCategoryName(getCategoryName(product.getCategoryId()));
            return product;
        });
        
        ApiResponse<Page<Product>> response = ApiResponse.success("获取商品列表成功", responseProducts);
        return ResponseEntity.ok(response);
    }
    
    private String getCategoryName(Long categoryId) {
        if (categoryId == null) return "默认分类";
        // 这里可以查询分类表获取分类名称
        // 暂时返回默认分类名称
        String[] categories = {"", "电子产品", "家居用品", "时尚服饰", "美妆护肤"};
        return categoryId > 0 && categoryId < categories.length ? categories[categoryId.intValue()] : "默认分类";
    }
    
    /**
     * 根据分类ID获取商品列表
     * 
     * @param categoryId 分类ID
     * @param pageable 分页参数
     * @return 商品分页列表
     */
    @GetMapping("/category/{categoryId}")
    public ResponseEntity<ApiResponse<Page<Product>>> getProductsByCategory(
            @PathVariable Long categoryId,
            Pageable pageable) {
        Page<Product> products = productService.getProductsByCategory(categoryId, pageable);
        ApiResponse<Page<Product>> response = ApiResponse.success("获取商品列表成功", products);
        return ResponseEntity.ok(response);
    }
    
    /**
     * 搜索商品
     * 
     * @param keyword 搜索关键词
     * @param pageable 分页参数
     * @return 商品分页列表
     */
    @GetMapping("/search")
    public ResponseEntity<ApiResponse<Page<Product>>> searchProducts(
            @RequestParam String keyword,
            Pageable pageable) {
        Page<Product> products = productService.searchProducts(keyword, pageable);
        ApiResponse<Page<Product>> response = ApiResponse.success("搜索商品成功", products);
        return ResponseEntity.ok(response);
    }
    
    /**
     * 获取商品详情
     * 
     * @param id 商品ID
     * @return 商品详情
     */
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Product>> getProductById(@PathVariable Long id) {
        Product product = productService.getProductById(id);
        if (product == null) {
            ApiResponse<Product> response = ApiResponse.failure("商品不存在");
            return ResponseEntity.notFound().build();
        }
        ApiResponse<Product> response = ApiResponse.success("获取商品详情成功", product);
        return ResponseEntity.ok(response);
    }
}
