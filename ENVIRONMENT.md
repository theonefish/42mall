# 多环境配置说明

## 环境配置文件

本项目支持以下环境配置：

### 1. application.yml (主配置)
- 通用配置
- 覆盖默认配置

### 2. application-dev.yml (开发环境)
- 自动更新表结构
- 显示SQL语句
- 调试模式

### 3. application-prod.yml (生产环境)
- 验证表结构
- 不显示SQL语句
- 性能优化

### 4. application-local.yml (本地开发)
- 自动更新表结构
- 显示SQL语句
- H2数据库支持

## 激活环境

### 方式一：命令行参数

```bash
# 开发环境
mvn spring-boot:run -Dspring-boot.run.profiles=dev

# 生产环境
mvn spring-boot:run -Dspring-boot.run.profiles=prod

# 本地环境
mvn spring-boot:run -Dspring-boot.run.profiles=local
```

### 方式二：环境变量

```bash
# Windows
set SPRING_PROFILES_ACTIVE=dev
mvn spring-boot:run

# Linux/Mac
export SPRING_PROFILES_ACTIVE=dev
mvn spring-boot:run
```

### 方式三：IDE配置

在IDE中配置运行参数：
```
-Dspring-boot.run.profiles=dev
```

### 方式四：application.yml配置

```yaml
spring:
  profiles:
    active: dev  # 修改为 dev, prod, local
```

## 环境配置对比

| 配置项 | dev | prod | local |
|--------|-----|------|-------|
| ddl-auto | update | validate | update |
| show-sql | true | false | true |
| logging.level | DEBUG | INFO | DEBUG |
| 数据库 | MySQL | MySQL | H2/MySQL |

## 生产环境部署

### 1. 打包应用

```bash
# 清理并打包
mvn clean package -DskipTests

# 或
mvn clean package -Dmaven.test.skip=true
```

### 2. 启动应用

```bash
# 启动生产环境应用
java -jar target/42mall-1.0.0.jar --spring.profiles.active=prod

# 指定端口启动
java -jar target/42mall-1.0.0.jar --server.port=8080 --spring.profiles.active=prod
```

### 3. Docker部署（可选）

创建 `Dockerfile`：

```dockerfile
FROM openjdk:17-jdk-slim
COPY target/42mall-1.0.0.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "/app.jar"]
```

构建并运行：

```bash
docker build -t 42mall .
docker run -p 8080:8080 42mall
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

# 日志级别
LOGGING_LEVEL_COM_MERCHANT=INFO
```

## 安全配置

### 开发环境
- 允许测试用户
- 关闭CSRF（API）
- 显示详细错误信息

### 生产环境
- 启用CSRF
- 关闭详细错误信息
- 启用HTTPS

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

## 监控和健康检查

### 健康检查端点

```bash
# 基础健康检查
curl http://localhost:8080/actuator/health

# 详细健康检查（需要配置）
curl http://localhost:8080/actuator/health/db
```

### 指标监控

```bash
# 应用指标
curl http://localhost:8080/actuator/metrics

# JVM指标
curl http://localhost:8080/actuator/metrics/jvm.memory.used
```

## CI/CD配置

### Jenkins配置

```groovy
pipeline {
    agent any
    environment {
        SPRING_PROFILES_ACTIVE = 'prod'
    }
    stages {
        stage('Build') {
            steps {
                sh 'mvn clean package -DskipTests'
            }
        }
        stage('Deploy') {
            steps {
                sh 'java -jar target/42mall-1.0.0.jar --spring.profiles.active=prod'
            }
        }
    }
}
```

### GitHub Actions配置

```yaml
name: Deploy to Production

on:
  push:
    branches: [ main ]

jobs:
  deploy:
    runs-on: ubuntu-latest
    steps:
    - uses: actions/checkout@v2
    - name: Set up JDK 17
      uses: actions/setup-java@v2
      with:
        java-version: '17'
    - name: Build with Maven
      run: mvn clean package -DskipTests
    - name: Deploy
      run: java -jar target/42mall-1.0.0.jar --spring.profiles.active=prod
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
- 关闭调试信息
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
