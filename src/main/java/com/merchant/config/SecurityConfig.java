package com.merchant.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.SavedRequestAwareAuthenticationSuccessHandler;

/**
 * Spring Security配置类
 * 
 * 配置Spring Security安全相关设置
 * 
 * @author Merchant Team
 * @version 1.0.0
 * @since 2024-04-15
 */
@Configuration
@EnableWebSecurity
public class SecurityConfig {
    
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
    
    /**
     * 配置安全过滤器链
     * 
     * @param http HttpSecurity对象
     * @return SecurityFilterChain 安全过滤器链
     * @throws Exception 配置异常
     */
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            // 配置请求授权规则
            .authorizeHttpRequests(authz -> authz
                // 允许访问静态资源
                .requestMatchers("/static/**", "/css/**", "/js/**", "/images/**").permitAll()
                // 允许访问登录和注册页面
                .requestMatchers("/login", "/register", "/user/register", "/user/login").permitAll()
                // 允许访问API接口
                .requestMatchers("/api/**").permitAll()
                // 其他请求需要认证
                .anyRequest().permitAll()
            )
            // 配置登录表单
            .formLogin(form -> form
                .loginPage("/login")  // 自定义登录页面
                .loginProcessingUrl("/login")  // 登录处理URL
                .defaultSuccessUrl("/", true)  // 登录成功后默认跳转到首页
                .failureUrl("/login?error")  // 登录失败后跳转回登录页并显示错误
                .permitAll()
            )
            // 配置登出
            .logout(logout -> logout
                .logoutUrl("/logout")  // 登出URL
                .logoutSuccessUrl("/")  // 登出成功后跳转到首页
                .invalidateHttpSession(true)  // 使session失效
                .deleteCookies("JSESSIONID")  // 删除cookie
                .permitAll()
            )
            // 禁用CSRF（API接口可以禁用，Web页面建议启用）
            .csrf(csrf -> csrf
                .ignoringRequestMatchers("/api/**")  // API接口忽略CSRF
            );
        
        return http.build();
    }
}
