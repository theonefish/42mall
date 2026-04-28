# 42mall 电商平台完善计划

## 当前项目概况

Spring Boot 3.2.5 + JPA + Thymeleaf + MySQL 电商平台，已有基础功能：用户注册登录、商品浏览搜索、购物车CRUD、订单管理、心愿清单。共9个Controller、49个接口、18个HTML模板。

---

## 第一阶段：基础完善（前端UI + 核心功能补齐）

### 1.1 统一页面风格
- **问题**：10个"简约风格"页面（about/privacy/terms等）与8个"完整风格"页面（首页/登录/购物车等）样式不一致
- **方案**：
  - 抽取公共 `layout.html`（Thymeleaf 布局模板），包含统一的页头/页脚/导航
  - 简约风页面改为继承公共布局，统一配色和字体
  - 所有页面共享同一套 Tailwind 自定义配置

### 1.2 完善静态内容页面
- **现状**：about/contact/faq/privacy/terms/shipping/returns/sustainability/gift-guide 共9个页面只有标题+链接，内容空洞
- **方案**：
  - about.html：补充品牌故事、成立时间、使命愿景、团队介绍
  - contact.html：添加客服邮箱、电话、在线客服入口、工作时间
  - faq.html：添加真实FAQ内容（下单、支付、配送、售后分类）
  - privacy.html：补充完整的隐私政策条款
  - terms.html：补充完整的服务条款
  - shipping.html：补充配送范围、时效、运费规则表格
  - returns.html：补充退换货流程、条件、时间线
  - sustainability.html：补充环保措施具体内容
  - gift-guide.html：添加按场景/预算/人群分类的礼品推荐

### 1.3 添加商品详情页
- **后端**：HomeController 新增 `@GetMapping("/products/{id}")` 路由
- **前端**：新建 `product-detail.html` 模板
  - 商品大图展示
  - 名称、价格（原价+优惠价）、库存状态
  - 加入购物车按钮
  - 收藏/加入心愿清单按钮
  - 商品详细描述
  - 相关商品推荐

### 1.4 添加公共Thymeleaf片段
- 创建 `templates/fragments/` 目录
- `header.html`：导航栏（首页、商品、购物车图标+数量、用户菜单）
- `footer.html`：页脚（关于我们、配送、退换、隐私、联系链接）
- `product-card.html`：商品卡片复用组件

### 1.5 前端JS交互增强
- 登录/注册页面：表单验证、异步提交、错误提示
- 商品列表：分类筛选、搜索、分页加载
- 购物车：加减数量、删除、全选、批量下单
- 商品详情：数量选择、加入购物车、收藏/取消收藏
- 订单页面：状态筛选、取消确认、查看详情
- 全局：用户登录状态检测、购物车数量气泡

---

## 第二阶段：后端功能增强

### 2.1 库存管理
- 加入购物车时校验库存
- 下单时扣减库存（事务保证）
- 取消订单时恢复库存
- ProductService 增加 `decreaseStock()` / `increaseStock()` 方法

### 2.2 购物车批量下单
- **现状**：只能单个商品从购物车下单
- **方案**：
  - 新增 `POST /api/orders/from-cart-batch` 接口
  - 接收商品ID列表，批量创建订单
  - 前端购物车页面增加"全选"和"批量结算"功能

### 2.3 订单完善
- 订单列表增加状态筛选（按 OrderStatus 枚举过滤）
- 订单详情页展示进度条（待支付→已支付→已发货→已签收）
- 模拟支付功能：`POST /api/orders/{id}/pay`（状态从PENDING变为PAID）

### 2.4 用户中心增强
- 收货地址管理：新增实体 `ShippingAddress`，支持多地址
- 修改密码功能：`PUT /api/users/password`
- 头像上传功能：`POST /api/users/avatar`

### 2.5 商品评论功能
- 新增实体 `Review`（评分1-5、内容、图片、用户ID、商品ID）
- Controller：`ReviewApiController`
- API：发表评论、查看商品评论列表、查看我的评论
- 商品详情页展示评论列表和评分

---

## 第三阶段：安全与运维

### 3.1 安全加固
- SecurityConfig：区分认证页面和非认证页面
  - `/cart`、`/orders`、`/profile/**`、`/wishlist` 需要登录
  - 购物车API、订单API、心愿清单API需要认证
- 数据库密码改为环境变量注入（`${DB_PASSWORD}`）
- 添加输入校验：防止XSS、SQL注入
- CSRF保护对Web页面启用

### 3.2 异常处理优化
- 增加自定义业务异常类（BusinessException、NotFoundException）
- GlobalExceptionHandler 增加更多异常类型处理
- 统一错误码体系

### 3.3 日志与监控
- 添加请求日志拦截器
- 记录关键操作日志（登录、下单、支付）
- `/actuator` 健康检查端点（需引入 spring-boot-starter-actuator）

### 3.4 数据库优化
- 移除 `schema.sql` 中的 `USE 42mall`（DataSource已指定）
- 解决 DatabaseConfig 和 DatabaseInitializer 重复问题
- 添加数据版本管理（Flyway）

---

## 第四阶段：运营与管理

### 4.1 管理员后台
- 新增 `AdminController`，路径 `/admin/**`
- 管理员角色：User 实体增加 `role` 字段（USER/ADMIN）
- 后台功能：
  - 商品管理：添加/编辑/上架/下架
  - 分类管理：添加/编辑/启用/禁用
  - 订单管理：查看所有订单、修改状态、发货
  - 用户管理：查看列表、禁用/启用
- 前端：新建 `templates/admin/` 目录，包含管理页面

### 4.2 数据统计首页
- 首页动态展示：热销商品、新品推荐、促销活动
- 添加 Banner 轮播图
- 首页加载商品数据（不再纯静态）

---

## 执行优先级

| 优先级 | 阶段 | 原因 |
|--------|------|------|
| P0 | 1.1 统一页面风格 | 影响用户第一印象，所有页面都受影响 |
| P0 | 1.3 添加商品详情页 | 核心购物流程缺失环节 |
| P0 | 1.5 前端JS交互增强 | 目前页面纯静态，无法与后端API交互 |
| P1 | 1.4 公共Thymeleaf片段 | 减少代码重复，后续维护更容易 |
| P1 | 2.1 库存管理 | 防止超卖，核心功能 |
| P1 | 2.2 购物车批量下单 | 改善用户体验 |
| P1 | 3.1 安全加固 | 上线前必须完成 |
| P2 | 1.2 完善静态内容页面 | 提升品牌专业度 |
| P2 | 2.3 订单完善 | 提升用户体验 |
| P2 | 2.4 用户中心增强 | 提升用户体验 |
| P3 | 2.5 商品评论 | 社交证明，提升转化 |
| P3 | 3.2-3.4 运维优化 | 长期维护需要 |
| P4 | 4.1 管理员后台 | 运营需要 |
| P4 | 4.2 数据统计首页 | 运营需要 |
