#!/bin/bash

# 42mall 项目运行脚本 (Linux/Mac)

echo "========================================"
echo "42mall 项目运行脚本"
echo "========================================"
echo ""

# 检查项目是否已编译
if [ ! -f "target/classes/com/merchant/MerchantApplication.class" ]; then
    echo "项目尚未编译，正在编译项目..."
    mvn clean compile -DskipTests
    echo ""
fi

# 询问用户使用哪个环境
echo "选择运行环境:"
echo "1. 开发环境 (dev)"
echo "2. 生产环境 (prod)"
echo "3. 本地环境 (local)"
echo ""
read -p "请输入选项 (1-3): " profile

case $profile in
    1)
        PROFILE="dev"
        ;;
    2)
        PROFILE="prod"
        ;;
    3)
        PROFILE="local"
        ;;
    *)
        echo "无效的选项"
        exit 1
        ;;
esac

echo ""
echo "========================================"
echo "启动应用..."
echo "========================================"
echo ""
echo "应用将在 http://localhost:8080 启动"
echo "环境: $PROFILE"
echo "按 Ctrl+C 停止应用"
echo ""

mvn spring-boot:run -Dspring-boot.run.profiles=$PROFILE
