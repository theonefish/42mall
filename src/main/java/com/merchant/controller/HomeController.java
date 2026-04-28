package com.merchant.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * 首页控制器
 * 
 * 处理首页相关的页面跳转
 * 
 * @author Merchant Team
 * @version 1.0.0
 * @since 2024-04-15
 */
@Controller
public class HomeController {
    
    /**
     * 显示首页
     * 
     * @return 首页视图名称
     */
    @GetMapping("/")
    public String index() {
        return "index";
    }
    
    /**
     * 显示登录页面
     * 
     * @return 登录页视图名称
     */
    @GetMapping("/login")
    public String login() {
        return "login";
    }
    
    /**
     * 显示注册页面
     * 
     * @return 注册页视图名称
     */
    @GetMapping("/register")
    public String register() {
        return "register";
    }
    
    /**
     * 显示购物车页面
     * 
     * @return 购物车页视图名称
     */
    @GetMapping("/cart")
    public String cart() {
        return "cart";
    }
    
    /**
     * 显示商品列表页面
     * 
     * @return 商品列表页视图名称
     */
    @GetMapping("/products")
    public String products() {
        return "products";
    }

    /**
     * 显示商品详情页面
     *
     * @return 商品详情页视图名称
     */
    @GetMapping("/products/{id}")
    public String productDetail() {
        return "product-detail";
    }
    
    /**
     * 显示用户中心页面
     * 
     * @return 用户中心页视图名称
     */
    @GetMapping("/profile")
    public String profile() {
        return "profile";
    }
    
    /**
     * 显示心愿清单页面
     * 
     * @return 心愿清单页视图名称
     */
    @GetMapping("/wishlist")
    public String wishlist() {
        return "wishlist";
    }
    
    /**
     * 显示订单列表页面
     * 
     * @return 订单列表页视图名称
     */
    @GetMapping("/orders")
    public String orders() {
        return "orders";
    }

    /**
     * 显示个人设置页面
     *
     * @return 个人设置页视图名称
     */
    @GetMapping("/profile/settings")
    public String profileSettings() {
        return "profile-settings";
    }

    /**
     * 显示礼品指南页面
     *
     * @return 礼品指南页视图名称
     */
    @GetMapping("/gift-guide")
    public String giftGuide() {
        return "gift-guide";
    }

    /**
     * 显示配送政策页面
     *
     * @return 配送政策页视图名称
     */
    @GetMapping("/shipping")
    public String shipping() {
        return "shipping";
    }

    /**
     * 显示退换保障页面
     *
     * @return 退换保障页视图名称
     */
    @GetMapping("/returns")
    public String returns() {
        return "returns";
    }

    /**
     * 显示可持续发展页面
     *
     * @return 可持续发展页视图名称
     */
    @GetMapping("/sustainability")
    public String sustainability() {
        return "sustainability";
    }

    /**
     * 显示联系我们页面
     *
     * @return 联系我们页视图名称
     */
    @GetMapping("/contact")
    public String contact() {
        return "contact";
    }

    /**
     * 显示关于我们页面
     *
     * @return 关于我们页视图名称
     */
    @GetMapping("/about")
    public String about() {
        return "about";
    }

    /**
     * 显示隐私政策页面
     *
     * @return 隐私政策页视图名称
     */
    @GetMapping("/privacy")
    public String privacy() {
        return "privacy";
    }

    /**
     * 显示服务条款页面
     *
     * @return 服务条款页视图名称
     */
    @GetMapping("/terms")
    public String terms() {
        return "terms";
    }

    /**
     * 显示常见问题页面
     *
     * @return 常见问题页视图名称
     */
    @GetMapping("/faq")
    public String faq() {
        return "faq";
    }
}
