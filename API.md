# API接口文档

## 概述

本项目提供RESTful API接口，支持商品管理、购物车、订单等核心功能。

## 基础信息

- **Base URL**: http://localhost:8080/api
- **Content-Type**: application/json
- **字符编码**: UTF-8

## 通用响应格式

### 成功响应

```json
{
  "success": true,
  "message": "操作成功",
  "data": {},
  "timestamp": 1681531234567
}
```

### 失败响应

```json
{
  "success": false,
  "message": "错误信息",
  "data": null,
  "timestamp": 1681531234567
}
```

## 认证方式

### Session认证（Web页面）

通过登录获取Session，后续请求自动携带Session ID。

### Token认证（API接口）

```http
Authorization: Bearer {token}
```

## 接口列表

---

## 用户接口

### 1. 用户注册

**接口**: `POST /api/users/register`

**描述**: 注册新用户

**请求体**:
```json
{
  "username": "testuser",
  "email": "test@example.com",
  "password": "password123",
  "confirmPassword": "password123"
}
```

**响应**:
```json
{
  "success": true,
  "message": "注册成功",
  "data": {
    "id": 1,
    "username": "testuser",
    "email": "test@example.com",
    "phone": null,
    "avatarUrl": null,
    "createdAt": "2024-04-15T10:00:00",
    "updatedAt": "2024-04-15T10:00:00"
  },
  "timestamp": 1681531234567
}
```

**错误码**:
- 400: 参数错误
- 409: 用户已存在

---

### 2. 用户登录

**接口**: `POST /api/users/login`

**描述**: 用户登录

**请求体**:
```json
{
  "username": "testuser",
  "password": "password123"
}
```

**响应**:
```json
{
  "success": true,
  "message": "登录成功",
  "data": {
    "id": 1,
    "username": "testuser",
    "email": "test@example.com",
    "phone": null,
    "avatarUrl": null
  },
  "timestamp": 1681531234567
}
```

**错误码**:
- 400: 参数错误
- 401: 用户名或密码错误

---

### 3. 获取用户信息

**接口**: `GET /api/users/profile`

**描述**: 获取当前用户信息

**请求头**:
```http
Authorization: Bearer {token}
```

**响应**:
```json
{
  "success": true,
  "message": "获取用户信息成功",
  "data": {
    "id": 1,
    "username": "testuser",
    "email": "test@example.com",
    "phone": "13800138000",
    "avatarUrl": "/uploads/avatar.jpg"
  },
  "timestamp": 1681531234567
}
```

**错误码**:
- 401: 未认证

---

### 4. 更新用户信息

**接口**: `PUT /api/users/profile`

**描述**: 更新当前用户信息

**请求头**:
```http
Authorization: Bearer {token}
```

**请求体**:
```json
{
  "email": "newemail@example.com",
  "phone": "13800138000",
  "avatarUrl": "/uploads/avatar.jpg"
}
```

**响应**:
```json
{
  "success": true,
  "message": "更新用户信息成功",
  "data": {
    "id": 1,
    "username": "testuser",
    "email": "newemail@example.com",
    "phone": "13800138000",
    "avatarUrl": "/uploads/avatar.jpg"
  },
  "timestamp": 1681531234567
}
```

**错误码**:
- 401: 未认证
- 400: 参数错误

---

## 商品接口

### 1. 获取商品列表（分页）

**接口**: `GET /api/products`

**描述**: 获取商品列表，支持分页

**请求参数**:
| 参数名 | 类型 | 必填 | 说明 |
|--------|------|------|------|
| page | int | 否 | 页码，默认0 |
| size | int | 否 | 每页数量，默认12 |

**响应**:
```json
{
  "success": true,
  "message": "获取商品列表成功",
  "data": {
    "content": [
      {
        "id": 1,
        "name": "高端无线耳机",
        "description": "高品质无线蓝牙耳机",
        "price": 899.00,
        "originalPrice": 1299.00,
        "stockQuantity": 100,
        "categoryId": 1,
        "imageUrl": "/static/images/earphones.jpg",
        "status": "ACTIVE"
      }
    ],
    "pageable": {
      "pageNumber": 0,
      "pageSize": 12,
      "sort": {
        "empty": false,
        "sorted": true,
        "unsorted": false
      }
    },
    "totalElements": 5,
    "totalPages": 1,
    "last": true
  },
  "timestamp": 1681531234567
}
```

---

### 2. 根据分类获取商品

**接口**: `GET /api/products/category/{categoryId}`

**描述**: 根据分类ID获取商品列表

**路径参数**:
| 参数名 | 类型 | 必填 | 说明 |
|--------|------|------|------|
| categoryId | long | 是 | 分类ID |

**响应**: 同上

---

### 3. 搜索商品

**接口**: `GET /api/products/search`

**描述**: 根据关键词搜索商品

**请求参数**:
| 参数名 | 类型 | 必填 | 说明 |
|--------|------|------|------|
| keyword | string | 是 | 搜索关键词 |
| page | int | 否 | 页码 |
| size | int | 否 | 每页数量 |

**响应**: 同上

---

### 4. 获取商品详情

**接口**: `GET /api/products/{id}`

**描述**: 根据商品ID获取商品详情

**路径参数**:
| 参数名 | 类型 | 必填 | 说明 |
|--------|------|------|------|
| id | long | 是 | 商品ID |

**响应**:
```json
{
  "success": true,
  "message": "获取商品详情成功",
  "data": {
    "id": 1,
    "name": "高端无线耳机",
    "description": "高品质无线蓝牙耳机，支持主动降噪",
    "price": 899.00,
    "originalPrice": 1299.00,
    "stockQuantity": 100,
    "categoryId": 1,
    "imageUrl": "/static/images/earphones.jpg",
    "status": "ACTIVE"
  },
  "timestamp": 1681531234567
}
```

**错误码**:
- 404: 商品不存在

---

## 购物车接口

### 1. 获取购物车内容

**接口**: `GET /api/cart`

**描述**: 获取当前用户购物车内容

**请求头**:
```http
Authorization: Bearer {token}
```

**响应**:
```json
{
  "success": true,
  "message": "获取购物车成功",
  "data": [
    {
      "id": 1,
      "userId": 1,
      "productId": 1,
      "quantity": 2,
      "createdAt": "2024-04-15T10:00:00",
      "updatedAt": "2024-04-15T10:00:00"
    }
  ],
  "timestamp": 1681531234567
}
```

**错误码**:
- 401: 未认证

---

### 2. 添加商品到购物车

**接口**: `POST /api/cart/items`

**描述**: 添加商品到购物车

**请求头**:
```http
Authorization: Bearer {token}
```

**请求体**:
```json
{
  "productId": 1,
  "quantity": 1
}
```

**响应**:
```json
{
  "success": true,
  "message": "添加到购物车成功",
  "data": {
    "id": 1,
    "userId": 1,
    "productId": 1,
    "quantity": 1,
    "createdAt": "2024-04-15T10:00:00",
    "updatedAt": "2024-04-15T10:00:00"
  },
  "timestamp": 1681531234567
}
```

**错误码**:
- 401: 未认证
- 400: 参数错误

---

### 3. 更新购物车商品数量

**接口**: `PUT /api/cart/items`

**描述**: 更新购物车中商品的数量

**请求头**:
```http
Authorization: Bearer {token}
```

**请求体**:
```json
{
  "productId": 1,
  "quantity": 3
}
```

**响应**:
```json
{
  "success": true,
  "message": "更新购物车成功",
  "data": {
    "id": 1,
    "userId": 1,
    "productId": 1,
    "quantity": 3,
    "createdAt": "2024-04-15T10:00:00",
    "updatedAt": "2024-04-15T10:00:00"
  },
  "timestamp": 1681531234567
}
```

**错误码**:
- 401: 未认证
- 404: 购物车项不存在

---

### 4. 从购物车删除商品

**接口**: `DELETE /api/cart/items`

**描述**: 从购物车中删除商品

**请求头**:
```http
Authorization: Bearer {token}
```

**请求参数**:
| 参数名 | 类型 | 必填 | 说明 |
|--------|------|------|------|
| productId | long | 是 | 商品ID |

**响应**:
```json
{
  "success": true,
  "message": "从购物车删除商品成功",
  "data": null,
  "timestamp": 1681531234567
}
```

**错误码**:
- 401: 未认证

---

### 5. 清空购物车

**接口**: `DELETE /api/cart`

**描述**: 清空当前用户购物车

**请求头**:
```http
Authorization: Bearer {token}
```

**响应**:
```json
{
  "success": true,
  "message": "清空购物车成功",
  "data": null,
  "timestamp": 1681531234567
}
```

**错误码**:
- 401: 未认证

---

### 6. 获取购物车商品数量

**接口**: `GET /api/cart/count`

**描述**: 获取购物车中商品的总数量

**请求头**:
```http
Authorization: Bearer {token}
```

**响应**:
```json
{
  "success": true,
  "message": "获取购物车数量成功",
  "data": 3,
  "timestamp": 1681531234567
}
```

**错误码**:
- 401: 未认证

---

## 订单接口

### 1. 创建订单

**接口**: `POST /api/orders`

**描述**: 创建新订单

**请求头**:
```http
Authorization: Bearer {token}
```

**请求体**:
```json
{
  "shippingAddress": "北京市朝阳区xxx街道xxx号",
  "totalAmount": 1798.00
}
```

**响应**:
```json
{
  "success": true,
  "message": "创建订单成功",
  "data": {
    "id": 1,
    "orderNumber": "ORD1234567890ABCD",
    "userId": 1,
    "totalAmount": 1798.00,
    "status": "PENDING",
    "shippingAddress": "北京市朝阳区xxx街道xxx号",
    "createdAt": "2024-04-15T10:00:00",
    "updatedAt": "2024-04-15T10:00:00"
  },
  "timestamp": 1681531234567
}
```

**错误码**:
- 401: 未认证
- 400: 参数错误

---

### 2. 获取用户订单列表

**接口**: `GET /api/orders`

**描述**: 获取当前用户订单列表（分页）

**请求头**:
```http
Authorization: Bearer {token}
```

**请求参数**:
| 参数名 | 类型 | 必填 | 说明 |
|--------|------|------|------|
| page | int | 否 | 页码 |
| size | int | 否 | 每页数量 |

**响应**:
```json
{
  "success": true,
  "message": "获取订单列表成功",
  "data": {
    "content": [
      {
        "id": 1,
        "orderNumber": "ORD1234567890ABCD",
        "userId": 1,
        "totalAmount": 1798.00,
        "status": "PENDING",
        "shippingAddress": "北京市朝阳区xxx街道xxx号",
        "createdAt": "2024-04-15T10:00:00",
        "updatedAt": "2024-04-15T10:00:00"
      }
    ],
    "pageable": {
      "pageNumber": 0,
      "pageSize": 10
    },
    "totalElements": 1,
    "totalPages": 1
  },
  "timestamp": 1681531234567
}
```

**错误码**:
- 401: 未认证

---

### 3. 获取订单详情

**接口**: `GET /api/orders/{orderNumber}`

**描述**: 根据订单编号获取订单详情

**请求头**:
```http
Authorization: Bearer {token}
```

**路径参数**:
| 参数名 | 类型 | 必填 | 说明 |
|--------|------|------|------|
| orderNumber | string | 是 | 订单编号 |

**响应**:
```json
{
  "success": true,
  "message": "获取订单详情成功",
  "data": {
    "id": 1,
    "orderNumber": "ORD1234567890ABCD",
    "userId": 1,
    "totalAmount": 1798.00,
    "status": "PENDING",
    "shippingAddress": "北京市朝阳区xxx街道xxx号",
    "createdAt": "2024-04-15T10:00:00",
    "updatedAt": "2024-04-15T10:00:00"
  },
  "timestamp": 1681531234567
}
```

**错误码**:
- 401: 未认证
- 404: 订单不存在

---

### 4. 更新订单状态

**接口**: `PATCH /api/orders/{id}/status`

**描述**: 更新订单状态

**请求头**:
```http
Authorization: Bearer {token}
```

**路径参数**:
| 参数名 | 类型 | 必填 | 说明 |
|--------|------|------|------|
| id | long | 是 | 订单ID |

**请求参数**:
| 参数名 | 类型 | 必填 | 说明 |
|--------|------|------|------|
| status | string | 是 | 订单状态: PENDING, PAID, SHIPPED, DELIVERED, CANCELLED |

**响应**:
```json
{
  "success": true,
  "message": "更新订单状态成功",
  "data": {
    "id": 1,
    "orderNumber": "ORD1234567890ABCD",
    "status": "PAID"
  },
  "timestamp": 1681531234567
}
```

**错误码**:
- 401: 未认证
- 400: 参数错误

---

### 5. 取消订单

**接口**: `POST /api/orders/{id}/cancel`

**描述**: 取消订单

**请求头**:
```http
Authorization: Bearer {token}
```

**路径参数**:
| 参数名 | 类型 | 必填 | 说明 |
|--------|------|------|------|
| id | long | 是 | 订单ID |

**响应**:
```json
{
  "success": true,
  "message": "取消订单成功",
  "data": {
    "id": 1,
    "orderNumber": "ORD1234567890ABCD",
    "status": "CANCELLED"
  },
  "timestamp": 1681531234567
}
```

**错误码**:
- 401: 未认证
- 400: 订单状态不允许取消

---

## API错误码说明

| 错误码 | 说明 |
|--------|------|
| 200 | 请求成功 |
| 400 | 请求参数错误 |
| 401 | 未认证 |
| 403 | 权限不足 |
| 404 | 资源不存在 |
| 500 | 服务器内部错误 |

## 测试工具

### 使用curl测试

```bash
# 获取商品列表
curl -X GET http://localhost:8080/api/products

# 用户注册
curl -X POST http://localhost:8080/api/users/register \
  -H "Content-Type: application/json" \
  -d '{"username":"testuser","email":"test@example.com","password":"password123","confirmPassword":"password123"}'

# 用户登录
curl -X POST http://localhost:8080/api/users/login \
  -H "Content-Type: application/json" \
  -d '{"username":"testuser","password":"password123"}'

# 添加商品到购物车
curl -X POST http://localhost:8080/api/cart/items \
  -H "Authorization: Bearer {token}" \
  -H "Content-Type: application/json" \
  -d '{"productId":1,"quantity":1}'
```

### 使用Postman测试

1. 导入API集合
2. 配置环境变量
3. 设置认证Token
4. 发送请求

## 版本控制

- **v1.0.0**: 初始版本
  - 用户管理
  - 商品管理
  - 购物车管理
  - 订单管理

## 更新日志

### v1.0.0 (2024-04-15)
- 初始版本发布
- 实现基础用户认证功能
- 实现商品管理功能
- 实现购物车功能
- 实现订单管理功能

## 联系方式

如有问题，请联系开发团队。
