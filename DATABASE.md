# 数据库配置说明

## 环境要求

- MySQL 8.0 或更高版本
- 数据库字符集：utf8mb4

## 配置步骤

### 1. 创建数据库

```sql
CREATE DATABASE IF NOT EXISTS 42mall CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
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

### 3. 数据库表结构

系统会自动创建以下表：

- **users** - 用户表
- **products** - 商品表
- **cart_items** - 购物车项表
- **orders** - 订单表
- **order_items** - 订单项表

### 4. 环境配置

#### 开发环境 (application-dev.yml)
```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/42mall?useSSL=false&serverTimezone=UTC&characterEncoding=utf8
    username: root
    password: your_password
  jpa:
    hibernate:
      ddl-auto: update  # 自动更新表结构
    show-sql: true      # 显示SQL语句
```

#### 生产环境 (application-prod.yml)
```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/42mall?useSSL=true&serverTimezone=UTC&characterEncoding=utf8
    username: root
    password: your_password
  jpa:
    hibernate:
      ddl-auto: validate  # 验证表结构
    show-sql: false       # 不显示SQL语句
```

## 数据库连接参数说明

- `useSSL=false` - 开发环境禁用SSL
- `serverTimezone=UTC` - 设置时区为UTC
- `characterEncoding=utf8` - 设置字符编码为UTF-8
- `allowPublicKeyRetrieval=true` - 允许公钥检索（MySQL 8.0+）

## 常见问题

### 1. 连接被拒绝
确保MySQL服务正在运行：
```bash
# Windows
net start mysql

# Linux
sudo systemctl start mysql
```

### 2. 权限不足
确保数据库用户有正确的权限：
```sql
GRANT ALL PRIVILEGES ON 42mall.* TO 'root'@'localhost';
FLUSH PRIVILEGES;
```

### 3. 时区错误
确保MySQL时区设置正确：
```sql
SET GLOBAL time_zone = '+00:00';
```

## 数据初始化

系统启动时会自动执行 `schema.sql` 文件初始化数据库表结构和示例数据。

如果需要手动初始化：
```bash
mysql -u root -p 42mall < src/main/resources/schema.sql
```

## 备份和恢复

### 备份数据库
```bash
mysqldump -u root -p 42mall > backup_42mall.sql
```

### 恢复数据库
```bash
mysql -u root -p 42mall < backup_42mall.sql
```
