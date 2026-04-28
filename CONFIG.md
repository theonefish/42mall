# 项目配置说明

## 项目基本信息

- **项目名称**: 42mall - The Precision Merchant
- **项目类型**: 高端电商平台
- **技术栈**: Spring Boot 3.2.5 + MySQL 8.0 + Thymeleaf + Tailwind CSS
- **Java版本**: 17
- **构建工具**: Maven / Gradle
- **版本**: 1.0.0

## 配置文件说明

### application.yml (主配置)

```yaml
server:
  port: 8080
  servlet:
    context-path: /

spring:
  datasource:
    url: jdbc:mysql://localhost:3306/42mall?useSSL=false&serverTimezone=UTC&characterEncoding=utf8
    username: root
    password: root
  jpa:
    hibernate:
      ddl-auto: update
    show-sql: true
  thymeleaf:
    cache: false
```

### application-dev.yml (开发环境)

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/42mall?useSSL=false&serverTimezone=UTC&characterEncoding=utf8
    username: root
    password: dev_password
  jpa:
    hibernate:
      ddl-auto: update
    show-sql: true
logging:
  level:
    com.merchant: DEBUG
```

### application-prod.yml (生产环境)

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/42mall?useSSL=true&serverTimezone=UTC&characterEncoding=utf8
    username: root
    password: prod_password
  jpa:
    hibernate:
      ddl-auto: validate
    show-sql: false
logging:
  level:
    com.merchant: INFO
```

## 环境变量配置

### 数据库配置

```bash
# 开发环境
SPRING_DATASOURCE_URL=jdbc:mysql://localhost:3306/42mall?useSSL=false&serverTimezone=UTC&characterEncoding=utf8
SPRING_DATASOURCE_USERNAME=root
SPRING_DATASOURCE_PASSWORD=dev_password

# 生产环境
SPRING_DATASOURCE_URL=jdbc:mysql://prod-db:3306/42mall?useSSL=true&serverTimezone=UTC&characterEncoding=utf8
SPRING_DATASOURCE_USERNAME=prod_user
SPRING_DATASOURCE_PASSWORD=prod_password
```

### 应用配置

```bash
# 端口
SERVER_PORT=8080

# 环境
SPRING_PROFILES_ACTIVE=dev

# 日志级别
LOGGING_LEVEL_COM_MERCHANT=DEBUG
```

## 安全配置

### Spring Security

```yaml
spring:
  security:
    user:
      name: admin
      password: {bcrypt}$2a$10$NmdqXGJ5qVvJ5qVvJ5qVvO5qVvJ5qVvJ5qVvJ5qVvJ5qVvJ5qVvJ5
```

### CORS配置

```yaml
merchant:
  cors:
    allowed-origins: "*"
    allowed-methods: GET,POST,PUT,DELETE,OPTIONS
    allowed-headers: "*"
    allow-credentials: true
    max-age: 3600
```

## 数据库配置

### MySQL配置

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/42mall?useSSL=false&serverTimezone=UTC&characterEncoding=utf8
    username: root
    password: root
    driver-class-name: com.mysql.cj.jdbc.Driver
    hikari:
      minimum-idle: 5
      maximum-pool-size: 20
      connection-timeout: 30000
      idle-timeout: 600000
      max-lifetime: 1800000
```

### JPA配置

```yaml
spring:
  jpa:
    hibernate:
      ddl-auto: update
    show-sql: true
    properties:
      hibernate:
        format_sql: true
        dialect: org.hibernate.dialect.MySQL8Dialect
        jdbc:
          batch_size: 20
```

## Thymeleaf配置

```yaml
spring:
  thymeleaf:
    cache: false
    prefix: classpath:/templates/
    suffix: .html
    mode: HTML
    encoding: UTF-8
```

## 静态资源配置

```yaml
spring:
  web:
    resources:
      static-locations: classpath:/static/
      chain:
        strategy:
          content:
            enabled: true
        cache: true
```

## 日志配置

### 开发环境

```yaml
logging:
  level:
    root: DEBUG
    com.merchant: DEBUG
    org.hibernate.SQL: DEBUG
```

### 生产环境

```yaml
logging:
  level:
    root: INFO
    com.merchant: INFO
    org.hibernate.SQL: INFO
```

## 文件上传配置

```yaml
spring:
  servlet:
    multipart:
      max-file-size: 10MB
      max-request-size: 10MB
```

## 分页配置

```yaml
merchant:
  pagination:
    default-page-size: 12
    max-page-size: 100
```

## 自定义配置

```yaml
merchant:
  # 上传配置
  upload:
    path: uploads/
    max-size: 10MB
    allowed-types: jpg,jpeg,png,gif
  # 分页配置
  pagination:
    default-page-size: 12
    max-page-size: 100
```

## 部署配置

### Docker部署

```yaml
# Docker环境变量
SPRING_DATASOURCE_URL=jdbc:mysql://db:3306/42mall
SPRING_DATASOURCE_USERNAME=root
SPRING_DATASOURCE_PASSWORD=root
SPRING_PROFILES_ACTIVE=prod
```

### Kubernetes部署

```yaml
# Kubernetes ConfigMap
apiVersion: v1
kind: ConfigMap
metadata:
  name: 42mall-config
data:
  application.yml: |
    spring:
      datasource:
        url: jdbc:mysql://mysql:3306/42mall
        username: root
        password: root
      jpa:
        hibernate:
          ddl-auto: validate
        show-sql: false
```

## 性能优化配置

### 连接池配置

```yaml
spring:
  datasource:
    hikari:
      minimum-idle: 5
      maximum-pool-size: 20
      connection-timeout: 30000
      idle-timeout: 600000
      max-lifetime: 1800000
```

### JPA批处理配置

```yaml
spring:
  jpa:
    properties:
      hibernate:
        jdbc:
          batch_size: 20
```

### 缓存配置

```yaml
spring:
  cache:
    type: redis
    redis:
      time-to-live: 3600000
```

## 监控配置

### Actuator配置

```yaml
management:
  endpoints:
    web:
      exposure:
        include: health,info,metrics
  endpoint:
    health:
      show-details: when-authorized
```

## 安全配置

### CSRF配置

```yaml
spring:
  security:
    csrf:
      enabled: true
```

### XSS防护

```yaml
spring:
  thymeleaf:
    cache: false
```

## 最佳实践

### 1. 配置管理
- 敏感信息使用环境变量
- 不要将密码提交到版本控制
- 使用配置中心（如Spring Cloud Config）

### 2. 日志管理
- 开发环境详细日志
- 生产环境简洁日志
- 使用日志文件输出

### 3. 安全配置
- 生产环境启用CSRF
- 关闭详细错误信息
- 使用HTTPS

### 4. 性能优化
- 生产环境关闭SQL显示
- 使用连接池
- 启用缓存

## 监控和维护

### 日志文件

```yaml
logging:
  file:
    name: logs/42mall.log
  logback:
    rollingpolicy:
      max-file-size: 10MB
      max-history: 30
```

### 健康检查

```bash
# 检查应用状态
curl http://localhost:8080/actuator/health

# 检查数据库连接
curl http://localhost:8080/actuator/health/db
```

### 性能监控

```bash
# 查看内存使用
curl http://localhost:8080/actuator/metrics/jvm.memory.used

# 查看线程数
curl http://localhost:8080/actuator/metrics/jvm.threads.count
```
