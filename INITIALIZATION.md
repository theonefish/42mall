# 项目初始化说明

## 环境准备

### 1. 安装Java 17

```bash
# 检查Java版本
java -version

# 如果未安装，请从 https://adoptium.net/ 下载并安装Java 17
```

### 2. 安装MySQL 8.0

```bash
# 检查MySQL是否运行
mysql -u root -p

# 如果未安装，请从 https://dev.mysql.com/downloads/ 下载并安装MySQL 8.0
```

### 3. 安装Maven 3.6+

```bash
# 检查Maven版本
mvn -version

# 如果未安装，请从 https://maven.apache.org/download.cgi 下载并安装Maven
```

## 项目配置

### 1. 配置数据库

```sql
-- 创建数据库
CREATE DATABASE IF NOT EXISTS 42mall CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

-- 授权用户（如果需要）
GRANT ALL PRIVILEGES ON 42mall.* TO 'root'@'localhost';
FLUSH PRIVILEGES;
```

### 2. 配置数据库连接

修改 `src/main/resources/application.yml` 文件中的数据库配置：

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/42mall?useSSL=false&serverTimezone=UTC&characterEncoding=utf8
    username: root
    password: your_password  # 修改为你的MySQL密码
    driver-class-name: com.mysql.cj.jdbc.Driver
```

### 3. 配置环境变量（可选）

创建 `.env` 文件：

```bash
# 数据库配置
DB_HOST=localhost
DB_PORT=3306
DB_NAME=42mall
DB_USERNAME=root
DB_PASSWORD=your_password
```

## 启动项目

### 方式一：使用Maven命令

```bash
# 构建项目
mvn clean compile

# 启动应用
mvn spring-boot:run
```

### 方式二：使用启动脚本

```bash
# Windows
start.bat

# Linux/Mac
chmod +x start.sh
./start.sh
```

### 方式三：使用IDE

1. 在IDE中导入项目（Maven项目）
2. 找到 `src/main/java/com/merchant/MerchantApplication.java`
3. 右键点击 `main` 方法，选择 "Run"

## 访问应用

启动成功后，访问：

- **首页**: http://localhost:8080
- **登录**: http://localhost:8080/login
- **注册**: http://localhost:8080/register
- **API健康检查**: http://localhost:8080/api/health

## 验证项目

### 1. 检查数据库表

```sql
USE 42mall;
SHOW TABLES;
```

应该看到以下表：
- users
- products
- cart_items
- orders
- order_items

### 2. 检查示例数据

```sql
SELECT * FROM products;
```

应该看到5个示例商品。

### 3. 检查应用日志

启动时应该看到类似以下日志：

```
========================================
42mall 电商平台启动成功！
访问地址：http://localhost:8080
========================================
```

## 常见问题

### 1. 端口被占用

```bash
# Windows
netstat -ano | findstr :8080
taskkill /PID <PID> /F

# Linux/Mac
lsof -i :8080
kill -9 <PID>
```

### 2. 数据库连接失败

- 检查MySQL服务是否运行
- 检查数据库名称是否正确
- 检查用户名和密码是否正确
- 检查防火墙设置

### 3. Maven依赖下载失败

```bash
# 清理Maven缓存
mvn clean install -U
```

### 4. 编译错误

```bash
# 检查Java版本
java -version

# 确保使用Java 17
export JAVA_HOME=/path/to/java17
```

## 开发建议

### 1. 开发环境配置

使用 `application-dev.yml` 配置：

```yaml
spring:
  jpa:
    hibernate:
      ddl-auto: update  # 自动更新表结构
    show-sql: true      # 显示SQL语句
```

### 2. 生产环境配置

使用 `application-prod.yml` 配置：

```yaml
spring:
  jpa:
    hibernate:
      ddl-auto: validate  # 验证表结构
    show-sql: false       # 不显示SQL语句
```

### 3. 日志配置

开发环境设置为DEBUG级别：

```yaml
logging:
  level:
    com.merchant: DEBUG
    org.hibernate.SQL: DEBUG
```

## 下一步

项目启动成功后，可以开始：

1. 开发用户认证功能
2. 开发商品管理功能
3. 开发购物车功能
4. 开发订单功能
5. 完善前端页面

## 技术支持

如有问题，请参考：
- Spring Boot官方文档: https://spring.io/projects/spring-boot
- MySQL官方文档: https://dev.mysql.com/doc/
- Maven官方文档: https://maven.apache.org/guides/
