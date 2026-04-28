# 42mall项目总结

## 项目概述

42mall是一个基于Spring Boot 3.2.5开发的高端电商平台，遵循DESIGN.md中的"建筑工作室"设计理念，强调结构清晰、空间层次感和中英文双语支持。

## 项目结构

```
42mall/
├── src/main/
│   ├── java/com/merchant/
│   │   ├── config/              # 配置类
│   │   │   ├── CorsConfig.java          # 跨域配置
│   │   │   ├── DatabaseConfig.java      # 数据库配置
│   │   │   ├── DataConfig.java          # 数据配置
│   │   │   ├── GlobalExceptionHandler.java  # 全局异常处理
│   │   │   ├── SecurityConfig.java      # 安全配置
│   │   │   ├── UploadConfig.java        # 文件上传配置
│   │   │   └── WebMvcConfig.java        # MVC配置
│   │   ├── controller/          # 控制器层
│   │   │   ├── ApiController.java               # API基础控制器
│   │   │   ├── CartApiController.java         # 购物车API控制器
│   │   │   ├── CartController.java            # 购物车控制器
│   │   │   ├── HomeController.java            # 首页控制器
│   │   │   ├── OrderApiController.java        # 订单API控制器
│   │   │   ├── OrderController.java           # 订单控制器
│   │   │   ├── OrderItemApiController.java    # 订单项API控制器
│   │   │   ├── OrderItemController.java       # 订单项控制器
│   │   │   ├── ProductApiController.java      # 商品API控制器
│   │   │   ├── ProductCategoryApiController.java  # 商品分类API控制器
│   │   │   ├── ProductCategoryController.java     # 商品分类控制器
│   │   │   ├── ProductController.java         # 商品控制器
│   │   │   ├── UserApiController.java         # 用户API控制器
│   │   │   └── UserController.java            # 用户控制器
│   │   ├── dto/                 # 数据传输对象
│   │   │   ├── AddToCartRequest.java        # 添加购物车请求
│   │   │   ├── ApiResponse.java             # 通用响应
│   │   │   ├── CartItemDto.java             # 购物车项DTO
│   │   │   ├── CreateOrderRequest.java      # 创建订单请求
│   │   │   ├── LoginRequest.java            # 登录请求
│   │   │   ├── OrderDetailDto.java          # 订单详情DTO
│   │   │   ├── OrderItemDto.java            # 订单项DTO
│   │   │   ├── PageResponse.java            # 分页响应
│   │   │   └── RegisterRequest.java         # 注册请求
│   │   ├── entity/              # 实体类
│   │   │   ├── CartItem.java                # 购物车项实体
│   │   │   ├── Order.java                   # 订单实体
│   │   │   ├── OrderItem.java               # 订单项实体
│   │   │   ├── Product.java                 # 商品实体
│   │   │   ├── ProductCategory.java         # 商品分类实体
│   │   │   └── User.java                    # 用户实体
│   │   ├── repository/          # 数据访问层
│   │   │   ├── CartItemRepository.java          # 购物车数据访问
│   │   │   ├── OrderItemRepository.java         # 订单项数据访问
│   │   │   ├── OrderRepository.java             # 订单数据访问
│   │   │   ├── ProductCategoryRepository.java   # 商品分类数据访问
│   │   │   ├── ProductRepository.java           # 商品数据访问
│   │   │   └── UserRepository.java              # 用户数据访问
│   │   ├── service/             # 业务逻辑层
│   │   │   ├── CartService.java               # 购物车服务
│   │   │   ├── DataLoader.java                # 数据初始化服务
│   │   │   ├── OrderItemService.java          # 订单项服务
│   │   │   ├── OrderService.java              # 订单服务
│   │   │   ├── ProductCategoryService.java    # 商品分类服务
│   │   │   ├── ProductService.java            # 商品服务
│   │   │   └── UserService.java               # 用户服务
│   │   ├── util/                # 工具类
│   │   │   └── OrderNumberUtil.java           # 订单编号生成工具
│   │   └── MerchantApplication.java         # 主应用启动类
│   └── resources/
│       ├── templates/           # Thymeleaf模板
│       │   ├── index.html                   # 首页
│       │   ├── user/                        # 用户相关模板
│       │   ├── products/                    # 商品相关模板
│       │   ├── cart.html                    # 购物车页面
│       │   └── order/                       # 订单相关模板
│       ├── static/              # 静态资源
│       │   ├── css/                         # 样式文件
│       │   ├── images/                      # 图片资源
│       │   └── js/                          # JavaScript文件
│       ├── application.yml                  # 主配置文件
│       ├── application-dev.yml              # 开发环境配置
│       ├── application-prod.yml             # 生产环境配置
│       ├── application-local.yml            # 本地环境配置
│       └── schema.sql                       # 数据库初始化脚本
├── pom.xml                      # Maven配置
├── README.md                    # 项目说明
├── DATABASE.md                  # 数据库说明
├── INITIALIZATION.md            # 初始化说明
├── ENVIRONMENT.md               # 环境配置说明
├── API.md                       # API文档
└── DESIGN.md                    # 设计文档
```

## 核心功能

### 1. 用户管理
- 用户注册
- 用户登录
- 用户信息管理
- 密码加密（BCrypt）

### 2. 商品管理
- 商品CRUD操作
- 商品分类管理
- 商品搜索（支持分页）
- 商品状态管理（上架/下架）

### 3. 购物车管理
- 添加商品到购物车
- 更新购物车商品数量
- 删除购物车商品
- 清空购物车
- 获取购物车商品数量

### 4. 订单管理
- 创建订单
- 订单查询（支持分页）
- 订单状态管理
- 订单取消
- 订单编号生成

### 5. 商品分类管理
- 分类CRUD操作
- 分类层级管理（父/子分类）
- 分类排序
- 分类启用/禁用

## 技术特点

### 后端技术
- **Spring Boot 3.2.5** - 应用框架
- **Spring Data JPA** - 数据持久化
- **Spring Security** - 安全认证
- **MySQL 8.0** - 数据库
- **Thymeleaf** - 模板引擎
- **Lombok** - 代码简化
- **Maven** - 项目管理

### 前端技术
- **Tailwind CSS** - 样式框架
- **Google Fonts** - Plus Jakarta Sans + Inter
- **Material Symbols** - 图标库

### 设计特色
1. **建筑工作室美学**：采用不对称布局和空间层次感
2. **无边框设计**：通过色彩层次和间距创建视觉边界
3. **玻璃态效果**：关键UI元素使用半透明和模糊效果
4. **中英文优化**：针对中文字符优化行高和间距

## 数据库设计

### 核心数据表

1. **users** - 用户表
2. **product_categories** - 商品分类表
3. **products** - 商品表
4. **cart_items** - 购物车项表
5. **orders** - 订单表
6. **order_items** - 订单项表

### 数据库特性

- 使用InnoDB引擎
- 支持外键约束
- 索引优化
- 时间戳自动管理
- UTF8MB4字符集支持

## API接口

### 用户接口
- `POST /api/users/register` - 用户注册
- `POST /api/users/login` - 用户登录
- `GET /api/users/profile` - 获取用户信息
- `PUT /api/users/profile` - 更新用户信息

### 商品接口
- `GET /api/products` - 获取商品列表（分页）
- `GET /api/products/category/{categoryId}` - 根据分类获取商品
- `GET /api/products/search` - 搜索商品
- `GET /api/products/{id}` - 获取商品详情

### 购物车接口
- `GET /api/cart` - 获取购物车内容
- `POST /api/cart/items` - 添加商品到购物车
- `PUT /api/cart/items` - 更新购物车商品数量
- `DELETE /api/cart/items` - 从购物车删除商品
- `DELETE /api/cart` - 清空购物车
- `GET /api/cart/count` - 获取购物车商品数量

### 订单接口
- `POST /api/orders` - 创建订单
- `GET /api/orders` - 获取用户订单列表
- `GET /api/orders/{orderNumber}` - 获取订单详情
- `PATCH /api/orders/{id}/status` - 更新订单状态
- `POST /api/orders/{id}/cancel` - 取消订单

### 商品分类接口
- `GET /api/categories` - 获取所有分类
- `GET /api/categories/enabled` - 获取启用的分类
- `GET /api/categories/parent/{parentId}` - 获取子分类
- `POST /api/categories` - 创建分类
- `PUT /api/categories/{id}` - 更新分类
- `DELETE /api/categories/{id}` - 删除分类

## 配置说明

### 环境配置

1. **开发环境** (application-dev.yml)
   - 自动更新表结构
   - 显示SQL语句
   - 调试模式

2. **生产环境** (application-prod.yml)
   - 验证表结构
   - 不显示SQL语句
   - 性能优化

3. **本地环境** (application-local.yml)
   - 自动更新表结构
   - 显示SQL语句
   - H2数据库支持

### 数据库配置

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/42mall?useSSL=false&serverTimezone=UTC&characterEncoding=utf8
    username: root
    password: your_password
    driver-class-name: com.mysql.cj.jdbc.Driver
```

## 快速开始

### 1. 环境准备

```bash
# 检查Java版本
java -version  # 需要Java 17+

# 检查Maven版本
mvn -version   # 需要Maven 3.6+

# 检查MySQL
mysql -u root -p
```

### 2. 配置数据库

```sql
CREATE DATABASE IF NOT EXISTS 42mall CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

### 3. 配置数据库连接

修改 `src/main/resources/application.yml` 文件中的数据库配置。

### 4. 启动项目

```bash
# 使用Maven运行
mvn spring-boot:run

# 或使用IDE运行MerchantApplication.main()
```

### 5. 访问应用

- 本地访问：http://localhost:8080
- API健康检查：http://localhost:8080/api/health

## 开发计划

### 已完成
- [x] 项目基础结构搭建
- [x] 数据库设计
- [x] 核心实体类创建
- [x] 数据访问层实现
- [x] 业务逻辑层实现
- [x] 控制器层实现
- [x] API接口实现
- [x] 配置文件创建
- [x] 文档编写

### 待完成
- [ ] 前端页面开发
- [ ] 用户认证功能完善
- [ ] 支付集成
- [ ] 物流跟踪
- [ ] 评论系统
- [ ] 收藏功能
- [ ] 优惠券系统
- [ ] 秒杀功能

## 注意事项

1. **密码安全**：用户密码使用BCrypt算法加密存储
2. **SQL注入防护**：使用JPA防止SQL注入
3. **XSS防护**：Thymeleaf默认启用XSS防护
4. **CSRF防护**：Spring Security默认启用CSRF防护
5. **跨域配置**：已配置CORS支持
6. **分页查询**：所有列表接口支持分页
7. **异常处理**：全局异常处理器统一处理异常

## 技术支持

如有问题，请参考：
- Spring Boot官方文档: https://spring.io/projects/spring-boot
- MySQL官方文档: https://dev.mysql.com/doc/
- Maven官方文档: https://maven.apache.org/guides/

## 更新日志

### v1.0.0 (2024-04-15)
- 初始版本发布
- 实现基础用户认证功能
- 实现商品管理功能
- 实现购物车功能
- 实现订单管理功能
- 实现商品分类管理功能
- 实现RESTful API接口
- 完成项目文档编写

## 贡献指南

1. Fork本项目
2. 创建功能分支 (`git checkout -b feature/AmazingFeature`)
3. 提交更改 (`git commit -m 'Add some AmazingFeature'`)
4. 推送到分支 (`git push origin feature/AmazingFeature`)
5. 开启Pull Request

## 许可证

MIT License

## 联系方式

如有问题，请联系开发团队。
