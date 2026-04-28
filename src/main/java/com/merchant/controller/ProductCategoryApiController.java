package com.merchant.controller;

import com.merchant.dto.ApiResponse;
import com.merchant.entity.ProductCategory;
import com.merchant.service.ProductCategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * 商品分类API控制器
 * 
 * 提供商品分类相关的RESTful API接口
 * 
 * @author Merchant Team
 * @version 1.0.0
 * @since 2024-04-15
 */
@RestController
@RequestMapping("/api/categories")
public class ProductCategoryApiController {
    
    @Autowired
    private ProductCategoryService categoryService;
    
    /**
     * 获取所有启用的分类
     * 
     * @return 启用的分类列表
     */
    @GetMapping("/enabled")
    public ResponseEntity<ApiResponse<List<ProductCategory>>> getEnabledCategories() {
        List<ProductCategory> categories = categoryService.getAllEnabledCategories();
        ApiResponse<List<ProductCategory>> response = ApiResponse.success("获取分类列表成功", categories);
        return ResponseEntity.ok(response);
    }
    
    /**
     * 根据父分类ID获取子分类
     * 
     * @param parentId 父分类ID
     * @return 子分类列表
     */
    @GetMapping("/parent/{parentId}")
    public ResponseEntity<ApiResponse<List<ProductCategory>>> getCategoriesByParentId(@PathVariable Long parentId) {
        List<ProductCategory> categories = categoryService.getCategoriesByParentId(parentId);
        ApiResponse<List<ProductCategory>> response = ApiResponse.success("获取子分类列表成功", categories);
        return ResponseEntity.ok(response);
    }
}
