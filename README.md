# 42mall - The Precision Merchant

![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.2.5-green)
![Java](https://img.shields.io/badge/Java-17-blue)
![MySQL](https://img.shields.io/badge/MySQL-8.0-orange)
![License](https://img.shields.io/badge/License-MIT-yellow)

一个基于Spring Boot 3.2.5开发的高端电商平台，遵循"建筑工作室"设计理念，强调结构清晰、空间层次感和中英文双语支持。

## 📋 目录

- [项目介绍](#-项目介绍)
- [技术栈](#-技术栈)
- [快速开始](#-快速开始)
- [项目结构](#-项目结构)
- [核心功能](#-核心功能)
- [API文档](#-api文档)
- [数据库设计](#-数据库设计)
- [配置说明](#-配置说明)
- [部署说明](#-部署说明)
- [贡献指南](#-贡献指南)
- [许可证](#-许可证)

## 📖 项目介绍

42mall是一个现代化的电商平台，采用Spring Boot框架构建，具有以下特点：

- **高端设计**: 基于建筑工作室设计理念，提供优雅的用户体验
- **模块化架构**: 清晰的分层架构，易于维护和扩展
- **中英文支持**: 完整的中英文双语支持
- **RESTful API**: 标准化的RESTful API设计
- **安全性**: 完善的安全机制，包括认证、授权和数据保护

## 🛠️ 技术栈

### 后端技术

- **Spring Boot 3.2.5** - 应用框架
- **Spring Data JPA** - 数据持久化
- **Spring Security** - 安全认证
- **MySQL 8.0** - 关系型数据库
- **Thymeleaf** - 模板引擎
- **Lombok** - 代码简化
- **Maven/Gradle** - 构建工具

### 前端技术

- **Tailwind CSS** - 样式框架
- **Google Fonts** - Plus Jakarta Sans + Inter
- **Material Symbols** - 图标库

### 开发工具

- **Java 17** - 编程语言
- **IntelliJ IDEA** - 集成开发环境
- **Postman** - API测试工具
- **Docker** - 容器化部署

## 🚀 快速开始

### 环境要求

- Java 17 或更高版本
- MySQL 8.0 或更高版本
- Maven 3.6+ 或 Gradle 8.0+
- Git

### 1. 克隆项目

```bash
git clone https://github.com/your-username/42mall.git
cd 42mall
```

### 2. 配置数据库

```sql
CREATE DATABASE IF NOT EXISTS 42mall CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

### 3. 配置数据库连接

修改 `src/main/resources/application.yml` 文件：

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/42mall?useSSL=false&serverTimezone=UTC&characterEncoding=utf8
    username: root
    password: your_password
```

### 4. 启动项目

```bash
# 使用Maven
mvn spring-boot:run

# 或使用Gradle
./gradlew bootRun
```

### 5. 访问应用

- 本地访问: http://localhost:8080
- API健康检查: http://localhost:8080/api/health

## 📁 项目结构

```
42mall/
├── src/main/
│   ├── java/com/merchant/
│   │   ├── config/              # 配置类
│   │   │   ├── CorsConfig.java
│   │   │   ├── DatabaseConfig.java
│   │   │   ├── SecurityConfig.java
│   │   │   └── WebMvcConfig.java
│   │   ├── controller/          # 控制器层
│   │   │   ├── CartController.java
│   │   │   ├── OrderController.java
│   │   │   ├── ProductController.java
│   │   │   └── UserController.java
│   │   ├── dto/                 # 数据传输对象
│   │   │   ├── ApiResponse.java
│   │   │   ├── CartItemDto.java
│   │   │   └── PageResponse.java
│   │   ├── entity/              # 实体类
│   │   │   ├── CartItem.java
│   │   │   ├── Order.java
│   │   │   ├── Product.java
│   │   │   └── User.java
│   │   ├── repository/          # 数据访问层
│   │   │   ├── CartItemRepository.java
│   │   │   ├── OrderRepository.java
│   │   │   ├── ProductRepository.java
│   │   │   └── UserRepository.java
│   │   ├── service/             # 业务逻辑层
│   │   │   ├── CartService.java
│   │   │   ├── OrderService.java
│   │   │   ├── ProductService.java
│   │   │   └── UserService.java
│   │   ├── util/                # 工具类
│   │   │   └── OrderNumberUtil.java
│   │   └── MerchantApplication.java
│   └── resources/
│       ├── templates/           # Thymeleaf模板
│       ├── static/              # 静态资源
│       ├── application.yml      # 主配置文件
│       └── schema.sql           # 数据库初始化脚本
├── pom.xml                      # Maven配置
├── README.md                    # 项目说明
├── DESIGN.md                    # 设计文档
├── DATABASE.md                  # 数据库说明
├── API.md                       # API文档
├── CONFIG.md                    # 配置说明
├── DEPLOYMENT.md                # 部署说明
└── PROJECT_SUMMARY.md           # 项目总结
```

## ✨ 核心功能

### 1. 用户管理
- 用户注册和登录
- 用户信息管理
- 密码加密（BCrypt）
- 会话管理

### 2. 商品管理
- 商品CRUD操作
- 商品分类管理
- 商品搜索（支持分页）
- 商品状态管理
- 库存管理

### 3. 购物车管理
- 添加商品到购物车
- 更新购物车商品数量
- 删除购物车商品
- 清空购物车
- 购物车商品统计

### 4. 订单管理
- 创建订单
- 订单查询（支持分页）
- 订单状态管理
- 订单取消
- 订单编号生成

### 5. 商品分类管理
- 分类CRUD操作
- 分类层级管理
- 分类排序
- 分类启用/禁用

## 📖 API文档

### 用户接口

| 接口 | 方法 | 描述 |
|------|------|------|
| `/api/users/register` | POST | 用户注册 |
| `/api/users/login` | POST | 用户登录 |
| `/api/users/profile` | GET | 获取用户信息 |
| `/api/users/profile` | PUT | 更新用户信息 |

### 商品接口

| 接口 | 方法 | 描述 |
|------|------|------|
| `/api/products` | GET | 获取商品列表（分页） |
| `/api/products/category/{categoryId}` | GET | 根据分类获取商品 |
| `/api/products/search` | GET | 搜索商品 |
| `/api/products/{id}` | GET | 获取商品详情 |

### 购物车接口

| 接口 | 方法 | 描述 |
|------|------|------|
| `/api/cart` | GET | 获取购物车内容 |
| `/api/cart/items` | POST | 添加商品到购物车 |
| `/api/cart/items` | PUT | 更新购物车商品数量 |
| `/api/cart/items` | DELETE | 从购物车删除商品 |
| `/api/cart` | DELETE | 清空购物车 |
| `/api/cart/count` | GET | 获取购物车商品数量 |

### 订单接口

| 接口 | 方法 | 描述 |
|------|------|------|
| `/api/orders` | POST | 创建订单 |
| `/api/orders` | GET | 获取用户订单列表 |
| `/api/orders/{orderNumber}` | GET | 获取订单详情 |
| `/api/orders/{id}/status` | PATCH | 更新订单状态 |
| `/api/orders/{id}/cancel` | POST | 取消订单 |

### 商品分类接口

| 接口 | 方法 | 描述 |
|------|------|------|
| `/api/categories` | GET | 获取所有分类 |
| `/api/categories/enabled` | GET | 获取启用的分类 |
| `/api/categories/parent/{parentId}` | GET | 获取子分类 |
| `/api/categories` | POST | 创建分类 |
| `/api/categories/{id}` | PUT | 更新分类 |
| `/api/categories/{id}` | DELETE | 删除分类 |

## 🗄️ 数据库设计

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

## ⚙️ 配置说明

### 环境配置

项目支持多种环境配置：

- **开发环境** (application-dev.yml)
- **生产环境** (application-prod.yml)
- **本地环境** (application-local.yml)

### 数据库配置

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/42mall?useSSL=false&serverTimezone=UTC&characterEncoding=utf8
    username: root
    password: your_password
```

### JPA配置

```yaml
spring:
  jpa:
    hibernate:
      ddl-auto: update
    show-sql: true
```

## 🚢 部署说明

### 本地部署

```bash
# Maven方式
mvn clean package -DskipTests
java -jar target/42mall-1.0.0.jar --spring.profiles.active=prod

# Gradle方式
./gradlew build -x test
java -jar build/libs/42mall-1.0.0.jar --spring.profiles.active=prod
```

### Docker部署

```bash
# 构建镜像
docker build -t 42mall:1.0.0 .

# 运行容器
docker run -d -p 8080:8080 42mall:1.0.0
```

详细部署说明请参考 [DEPLOYMENT.md](DEPLOYMENT.md)

## 🤝 贡献指南

1. Fork本项目
2. 创建功能分支 (`git checkout -b feature/AmazingFeature`)
3. 提交更改 (`git commit -m 'Add some AmazingFeature'`)
4. 推送到分支 (`git push origin feature/AmazingFeature`)
5. 开启Pull Request

## 📄 许可证

本项目采用 MIT 许可证 - 查看 [LICENSE](LICENSE) 文件了解详情。

## 📞 联系方式

如有问题，请联系开发团队。

## 🙏 致谢

感谢所有为42mall项目做出贡献的开发者和用户！

---

**注意**: 本项目仍在开发中，部分功能可能尚未实现。
