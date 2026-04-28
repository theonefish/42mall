#!/bin/bash

# 42mall 项目检查脚本 (Linux/Mac)

echo "========================================"
echo "42mall 项目检查脚本"
echo "========================================"
echo ""

ERROR_COUNT=0

# 检查Java是否安装
echo "[检查1/10] 检查Java环境..."
if ! command -v java &> /dev/null; then
    echo "错误: 未找到Java，请安装Java 17或更高版本"
    ((ERROR_COUNT++))
else
    echo "Java版本:"
    java -version
    echo ""
fi

# 检查Maven是否安装
echo "[检查2/10] 检查Maven环境..."
if ! command -v mvn &> /dev/null; then
    echo "警告: 未找到Maven，将尝试使用Gradle"
    echo ""
else
    echo "Maven版本:"
    mvn -version
    echo ""
fi

# 检查MySQL是否安装
echo "[检查3/10] 检查MySQL环境..."
if ! command -v mysql &> /dev/null; then
    echo "警告: 未找到MySQL客户端"
    echo ""
else
    echo "MySQL版本:"
    mysql -version
    echo ""
fi

# 检查项目文件
echo "[检查4/10] 检查项目文件..."

if [ ! -f "pom.xml" ]; then
    echo "错误: 未找到pom.xml"
    ((ERROR_COUNT++))
else
    echo "pom.xml: 存在"
fi

if [ ! -f "src/main/java/com/merchant/MerchantApplication.java" ]; then
    echo "错误: 未找到主应用类"
    ((ERROR_COUNT++))
else
    echo "MerchantApplication.java: 存在"
fi

if [ ! -f "src/main/resources/application.yml" ]; then
    echo "错误: 未找到application.yml"
    ((ERROR_COUNT++))
else
    echo "application.yml: 存在"
fi

if [ ! -f "src/main/resources/schema.sql" ]; then
    echo "错误: 未找到schema.sql"
    ((ERROR_COUNT++))
else
    echo "schema.sql: 存在"
fi

echo ""

# 检查数据库连接
echo "[检查5/10] 检查数据库连接..."
if mysql -u root -e "SELECT 1" &> /dev/null; then
    echo "MySQL数据库连接成功"
    echo ""
else
    echo "警告: MySQL数据库连接失败，请确保MySQL已启动"
    echo ""
fi

# 检查配置文件
echo "[检查6/10] 检查配置文件..."

if [ -f "src/main/resources/application-dev.yml" ]; then
    echo "application-dev.yml: 存在"
else
    echo "警告: application-dev.yml 不存在"
fi

if [ -f "src/main/resources/application-prod.yml" ]; then
    echo "application-prod.yml: 存在"
else
    echo "警告: application-prod.yml 不存在"
fi

if [ -f "src/main/resources/application-local.yml" ]; then
    echo "application-local.yml: 存在"
else
    echo "警告: application-local.yml 不存在"
fi

echo ""

# 检查实体类
echo "[检查7/10] 检查实体类..."
ENTITY_COUNT=0

if [ -f "src/main/java/com/merchant/entity/User.java" ]; then
    echo "User.java: 存在"
    ((ENTITY_COUNT++))
fi

if [ -f "src/main/java/com/merchant/entity/Product.java" ]; then
    echo "Product.java: 存在"
    ((ENTITY_COUNT++))
fi

if [ -f "src/main/java/com/merchant/entity/Order.java" ]; then
    echo "Order.java: 存在"
    ((ENTITY_COUNT++))
fi

if [ -f "src/main/java/com/merchant/entity/CartItem.java" ]; then
    echo "CartItem.java: 存在"
    ((ENTITY_COUNT++))
fi

if [ -f "src/main/java/com/merchant/entity/OrderItem.java" ]; then
    echo "OrderItem.java: 存在"
    ((ENTITY_COUNT++))
fi

if [ -f "src/main/java/com/merchant/entity/ProductCategory.java" ]; then
    echo "ProductCategory.java: 存在"
    ((ENTITY_COUNT++))
fi

echo "实体类总数: $ENTITY_COUNT"
echo ""

# 检查服务类
echo "[检查8/10] 检查服务类..."
SERVICE_COUNT=0

if [ -f "src/main/java/com/merchant/service/UserService.java" ]; then
    echo "UserService.java: 存在"
    ((SERVICE_COUNT++))
fi

if [ -f "src/main/java/com/merchant/service/ProductService.java" ]; then
    echo "ProductService.java: 存在"
    ((SERVICE_COUNT++))
fi

if [ -f "src/main/java/com/merchant/service/OrderService.java" ]; then
    echo "OrderService.java: 存在"
    ((SERVICE_COUNT++))
fi

if [ -f "src/main/java/com/merchant/service/CartService.java" ]; then
    echo "CartService.java: 存在"
    ((SERVICE_COUNT++))
fi

echo "服务类总数: $SERVICE_COUNT"
echo ""

# 检查控制器类
echo "[检查9/10] 检查控制器类..."
CONTROLLER_COUNT=0

if [ -f "src/main/java/com/merchant/controller/UserController.java" ]; then
    echo "UserController.java: 存在"
    ((CONTROLLER_COUNT++))
fi

if [ -f "src/main/java/com/merchant/controller/ProductController.java" ]; then
    echo "ProductController.java: 存在"
    ((CONTROLLER_COUNT++))
fi

if [ -f "src/main/java/com/merchant/controller/OrderController.java" ]; then
    echo "OrderController.java: 存在"
    ((CONTROLLER_COUNT++))
fi

if [ -f "src/main/java/com/merchant/controller/CartController.java" ]; then
    echo "CartController.java: 存在"
    ((CONTROLLER_COUNT++))
fi

echo "控制器类总数: $CONTROLLER_COUNT"
echo ""

# 检查文档
echo "[检查10/10] 检查文档..."
if [ -f "README.md" ]; then
    echo "README.md: 存在"
else
    echo "警告: README.md 不存在"
fi

if [ -f "API.md" ]; then
    echo "API.md: 存在"
else
    echo "警告: API.md 不存在"
fi

if [ -f "DATABASE.md" ]; then
    echo "DATABASE.md: 存在"
else
    echo "警告: DATABASE.md 不存在"
fi

echo ""

# 检查结果
echo "========================================"
echo "检查结果"
echo "========================================"
echo ""

if [ $ERROR_COUNT -eq 0 ]; then
    echo "✓ 项目检查通过！"
    echo ""
    echo "项目准备就绪，可以开始运行！"
    echo ""
    echo "运行命令:"
    echo "  mvn spring-boot:run"
    echo ""
else
    echo "✗ 项目检查发现 $ERROR_COUNT 个错误"
    echo ""
    echo "请修复上述问题后再运行项目"
    echo ""
fi
