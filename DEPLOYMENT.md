# 项目部署说明

## 部署环境

### 1. 开发环境
- 操作系统: Windows/Mac/Linux
- Java版本: 17+
- MySQL版本: 8.0+
- 构建工具: Maven/Gradle

### 2. 测试环境
- 操作系统: Linux
- Java版本: 17+
- MySQL版本: 8.0+
- 构建工具: Maven/Gradle

### 3. 生产环境
- 操作系统: Linux (CentOS 7+/Ubuntu 20.04+)
- Java版本: 17+
- MySQL版本: 8.0+
- 构建工具: Maven/Gradle

## 部署方式

### 方式一：本地部署

#### 1. Maven方式

```bash
# 构建项目
mvn clean package -DskipTests

# 启动应用
java -jar target/42mall-1.0.0.jar --spring.profiles.active=dev
```

#### 2. Gradle方式

```bash
# 构建项目
./gradlew build -x test

# 启动应用
java -jar build/libs/42mall-1.0.0.jar --spring.profiles.active=dev
```

### 方式二：Docker部署

#### 1. 构建Docker镜像

```bash
# 构建镜像
docker build -t 42mall:1.0.0 .

# 或使用Maven插件
mvn spring-boot:build-image
```

#### 2. 运行Docker容器

```bash
# 创建网络
docker network create 42mall-network

# 运行MySQL
docker run -d \
  --name mysql \
  --network 42mall-network \
  -e MYSQL_ROOT_PASSWORD=root \
  -e MYSQL_DATABASE=42mall \
  -p 3306:3306 \
  mysql:8.0

# 运行应用
docker run -d \
  --name 42mall \
  --network 42mall-network \
  -e SPRING_DATASOURCE_URL=jdbc:mysql://mysql:3306/42mall \
  -e SPRING_DATASOURCE_USERNAME=root \
  -e SPRING_DATASOURCE_PASSWORD=root \
  -e SPRING_PROFILES_ACTIVE=prod \
  -p 8080:8080 \
  42mall:1.0.0
```

#### 3. Docker Compose部署

创建 `docker-compose.yml`:

```yaml
version: '3.8'

services:
  mysql:
    image: mysql:8.0
    container_name: mysql
    environment:
      MYSQL_ROOT_PASSWORD: root
      MYSQL_DATABASE: 42mall
    ports:
      - "3306:3306"
    volumes:
      - mysql-data:/var/lib/mysql
    networks:
      - 42mall-network

  app:
    image: 42mall:1.0.0
    container_name: 42mall
    environment:
      SPRING_DATASOURCE_URL: jdbc:mysql://mysql:3306/42mall
      SPRING_DATASOURCE_USERNAME: root
      SPRING_DATASOURCE_PASSWORD: root
      SPRING_PROFILES_ACTIVE: prod
    ports:
      - "8080:8080"
    depends_on:
      - mysql
    networks:
      - 42mall-network

volumes:
  mysql-data:

networks:
  42mall-network:
    driver: bridge
```

运行:

```bash
docker-compose up -d
```

### 方式三：Kubernetes部署

#### 1. 创建ConfigMap

```yaml
# configmap.yaml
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

#### 2. 创建Secret

```yaml
# secret.yaml
apiVersion: v1
kind: Secret
metadata:
  name: 42mall-secret
type: Opaque
data:
  mysql-password: cm9vdA==  # base64编码的root
```

#### 3. 创建Deployment

```yaml
# deployment.yaml
apiVersion: apps/v1
kind: Deployment
metadata:
  name: 42mall
spec:
  replicas: 3
  selector:
    matchLabels:
      app: 42mall
  template:
    metadata:
      labels:
        app: 42mall
    spec:
      containers:
      - name: 42mall
        image: 42mall:1.0.0
        ports:
        - containerPort: 8080
        env:
        - name: SPRING_DATASOURCE_URL
          value: jdbc:mysql://mysql:3306/42mall
        - name: SPRING_DATASOURCE_USERNAME
          value: root
        - name: SPRING_DATASOURCE_PASSWORD
          valueFrom:
            secretKeyRef:
              name: 42mall-secret
              key: mysql-password
        - name: SPRING_PROFILES_ACTIVE
          value: prod
```

#### 4. 创建Service

```yaml
# service.yaml
apiVersion: v1
kind: Service
metadata:
  name: 42mall-service
spec:
  selector:
    app: 42mall
  ports:
  - protocol: TCP
    port: 80
    targetPort: 8080
  type: LoadBalancer
```

#### 5. 创建Ingress

```yaml
# ingress.yaml
apiVersion: networking.k8s.io/v1
kind: Ingress
metadata:
  name: 42mall-ingress
spec:
  rules:
  - host: 42mall.example.com
    http:
      paths:
      - path: /
        pathType: Prefix
        backend:
          service:
            name: 42mall-service
            port:
              number: 80
```

### 方式四：CI/CD部署

#### 1. Jenkins部署

创建 `Jenkinsfile`:

```groovy
pipeline {
    agent any
    environment {
        SPRING_PROFILES_ACTIVE = 'prod'
    }
    stages {
        stage('Checkout') {
            steps {
                checkout scm
            }
        }
        stage('Build') {
            steps {
                sh 'mvn clean package -DskipTests'
            }
        }
        stage('Test') {
            steps {
                sh 'mvn test'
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

#### 2. GitHub Actions部署

创建 `.github/workflows/deploy.yml`:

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
      run: |
        java -jar target/42mall-1.0.0.jar --spring.profiles.active=prod
```

## 部署步骤

### 1. 准备环境

```bash
# 检查Java版本
java -version

# 检查MySQL版本
mysql -version

# 检查Maven版本
mvn -version
```

### 2. 配置数据库

```sql
-- 创建数据库
CREATE DATABASE IF NOT EXISTS 42mall CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

-- 授权用户
GRANT ALL PRIVILEGES ON 42mall.* TO 'root'@'localhost';
FLUSH PRIVILEGES;
```

### 3. 配置应用

修改 `src/main/resources/application.yml`:

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/42mall?useSSL=false&serverTimezone=UTC&characterEncoding=utf8
    username: root
    password: your_password
```

### 4. 构建项目

```bash
# Maven
mvn clean package -DskipTests

# Gradle
./gradlew build -x test
```

### 5. 启动应用

```bash
# 开发环境
java -jar target/42mall-1.0.0.jar --spring.profiles.active=dev

# 生产环境
java -jar target/42mall-1.0.0.jar --spring.profiles.active=prod
```

### 6. 验证部署

```bash
# 检查应用状态
curl http://localhost:8080/api/health

# 检查数据库连接
curl http://localhost:8080/api/db/health
```

## 部署验证

### 1. 应用健康检查

```bash
# 基础健康检查
curl http://localhost:8080/actuator/health

# 详细健康检查
curl http://localhost:8080/actuator/health/db
curl http://localhost:8080/actuator/health/diskspace
```

### 2. 应用日志检查

```bash
# 查看应用日志
tail -f logs/42mall.log

# 检查错误日志
grep -i "error" logs/42mall.log
```

### 3. 数据库连接检查

```bash
# 检查数据库连接
mysql -u root -p -e "USE 42mall; SHOW TABLES;"
```

### 4. API接口检查

```bash
# 检查API接口
curl http://localhost:8080/api/products
curl http://localhost:8080/api/categories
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

```bash
# 检查MySQL服务状态
systemctl status mysql

# 检查防火墙设置
ufw status
```

### 3. 内存不足

```bash
# 增加JVM内存
java -jar -Xms512m -Xmx1024m target/42mall-1.0.0.jar
```

### 4. 端点未暴露

```yaml
# application.yml
management:
  endpoints:
    web:
      exposure:
        include: health,info,metrics
```

## 性能优化

### 1. JVM参数优化

```bash
java -jar \
  -Xms512m \
  -Xmx1024m \
  -XX:+UseG1GC \
  -XX:MaxGCPauseMillis=200 \
  -XX:+HeapDumpOnOutOfMemoryError \
  target/42mall-1.0.0.jar
```

### 2. 数据库连接池优化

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

### 3. 缓存优化

```yaml
spring:
  cache:
    type: redis
  redis:
    time-to-live: 3600000
```

## 监控和维护

### 1. 日志监控

```bash
# 实时监控日志
tail -f logs/42mall.log

# 检查错误
grep -i "error" logs/42mall.log | tail -100
```

### 2. 性能监控

```bash
# 查看应用指标
curl http://localhost:8080/actuator/metrics

# 查看JVM内存
curl http://localhost:8080/actuator/metrics/jvm.memory.used
```

### 3. 健康检查

```bash
# 定期健康检查
curl -s http://localhost:8080/actuator/health | jq '.status'
```

## 安全加固

### 1. HTTPS配置

```yaml
server:
  port: 8443
  ssl:
    enabled: true
    key-store: classpath:keystore.p12
    key-store-password: your_password
    key-store-type: PKCS12
```

### 2. 防火墙配置

```bash
# 开放必要端口
ufw allow 8080/tcp
ufw allow 8443/tcp
```

### 3. 数据库安全

```sql
-- 创建专用用户
CREATE USER '42mall_user'@'localhost' IDENTIFIED BY 'strong_password';
GRANT SELECT, INSERT, UPDATE, DELETE ON 42mall.* TO '42mall_user'@'localhost';
FLUSH PRIVILEGES;
```

## 备份和恢复

### 1. 数据库备份

```bash
# 备份数据库
mysqldump -u root -p 42mall > backup_$(date +%Y%m%d).sql

# 压缩备份
mysqldump -u root -p 42mall | gzip > backup_$(date +%Y%m%d).sql.gz
```

### 2. 数据库恢复

```bash
# 恢复数据库
mysql -u root -p 42mall < backup_20240415.sql

# 解压恢复
gunzip < backup_20240415.sql.gz | mysql -u root -p 42mall
```

### 3. 应用备份

```bash
# 备份应用
tar -czf 42mall-backup-$(date +%Y%m%d).tar.gz target/42mall-1.0.0.jar

# 备份配置
tar -czf 42mall-config-backup-$(date +%Y%m%d).tar.gz src/main/resources/
```

## 扩展和升级

### 1. 版本升级

```bash
# 停止应用
systemctl stop 42mall

# 备份旧版本
cp target/42mall-1.0.0.jar target/42mall-1.0.0.jar.bak

# 部署新版本
cp target/42mall-2.0.0.jar target/42mall-1.0.0.jar

# 启动应用
systemctl start 42mall
```

### 2. 功能扩展

1. 添加新模块
2. 更新依赖
3. 运行测试
4. 部署更新

## 故障排查

### 1. 应用无法启动

```bash
# 检查日志
tail -f logs/42mall.log

# 检查端口
netstat -tuln | grep 8080

# 检查内存
free -h
```

### 2. 数据库连接失败

```bash
# 检查数据库服务
systemctl status mysql

# 检查网络
ping localhost

# 检查防火墙
ufw status
```

### 3. API响应慢

```bash
# 检查应用日志
grep -i "slow" logs/42mall.log

# 检查数据库查询
mysql -u root -p -e "SHOW PROCESSLIST;"

# 检查系统资源
top
```

## 维护计划

### 1. 日常维护

- 检查应用状态
- 查看应用日志
- 检查数据库连接

### 2. 周维护

- 备份数据库
- 清理日志文件
- 检查系统资源

### 3. 月维护

- 更新安全补丁
- 检查性能指标
- 优化数据库

## 联系方式

如有问题，请联系开发团队。
