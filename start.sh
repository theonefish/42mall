#!/bin/bash

# 42mall 项目启动脚本 (Linux/Mac)

echo "========================================"
echo "42mall 项目启动脚本"
echo "========================================"
echo ""

# 检查Java是否安装
if ! command -v java &> /dev/null; then
    echo "错误: 未找到Java，请安装Java 17或更高版本"
    exit 1
fi

echo "[1/4] 检查Java环境..."
java -version
echo ""

# 检查Maven是否安装
if ! command -v mvn &> /dev/null; then
    echo "警告: 未找到Maven，尝试使用Gradle..."
    echo ""
fi

# 检查数据库是否运行
if ! command -v mysql &> /dev/null; then
    echo "警告: 未找到MySQL客户端"
    echo ""
else
    echo "[3/4] 检查数据库连接..."
    if mysql -u root -e "SELECT 1" &> /dev/null; then
        echo "MySQL数据库连接成功"
        echo ""
    else
        echo "警告: MySQL数据库连接失败，请确保MySQL已启动"
        echo ""
    fi
fi

# 询问用户使用哪个构建工具
echo "[4/4] 选择构建工具:"
echo "1. Maven (推荐)"
echo "2. Gradle"
echo ""
read -p "请输入选项 (1-2): " choice

if [ "$choice" == "1" ]; then
    echo ""
    echo "========================================"
    echo "使用Maven构建项目..."
    echo "========================================"
    echo ""
    
    # 清理项目
    echo "正在清理项目..."
    mvn clean
    
    # 编译项目
    echo "正在编译项目..."
    mvn compile
    
    # 运行项目
    echo ""
    echo "========================================"
    echo "启动应用..."
    echo "========================================"
    echo ""
    echo "应用将在 http://localhost:8080 启动"
    echo "按 Ctrl+C 停止应用"
    echo ""
    
    mvn spring-boot:run
    
elif [ "$choice" == "2" ]; then
    echo ""
    echo "========================================"
    echo "使用Gradle构建项目..."
    echo "========================================"
    echo ""
    
    # 检查Gradle是否安装
    if ! command -v gradle &> /dev/null; then
        echo "错误: 未找到Gradle，请安装Gradle"
        exit 1
    fi
    
    echo "Gradle版本:"
    gradle -version
    echo ""
    
    # 清理项目
    echo "正在清理项目..."
    gradle clean
    
    # 构建项目
    echo "正在构建项目..."
    gradle build -x test
    
    # 运行项目
    echo ""
    echo "========================================"
    echo "启动应用..."
    echo "========================================"
    echo ""
    echo "应用将在 http://localhost:8080 启动"
    echo "按 Ctrl+C 停止应用"
    echo ""
    
    java -jar build/libs/42mall-1.0.0.jar
    
else
    echo "无效的选项，请重新运行脚本"
    exit 1
fi
