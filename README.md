# 新粮生物 - 粮食检测平台

完整的粮食检测管理平台，包含三端代码：

## 项目结构

```
grain-test-platform/
├── backend/          # Spring Boot 后台API服务
├── frontend/         # Vue3 管理后台
├── miniprogram/      # 微信小程序
└── database/         # 数据库SQL脚本
```

## 技术栈

| 端 | 技术 |
|---|---|
| 后台 | Java 17 + Spring Boot 3.2 + MyBatis-Plus + JWT |
| 前端 | Vue 3 + Element Plus + Vite + Vue Router + Pinia |
| 小程序 | 微信原生小程序 |
| 数据库 | MySQL 8.0 |

---

## 一、数据库初始化

```bash
mysql -u root -p < database/init.sql
```

默认管理员账号：`admin` / `admin123`

---

## 二、后台启动 (Spring Boot)

### 前置条件
- JDK 17+
- Maven 3.8+
- MySQL 8.0+

### 配置
修改 `backend/src/main/resources/application.yml`：
- 数据库连接地址、用户名、密码
- 微信小程序 appid/secret
- JWT 密钥

### 启动
```bash
cd backend
mvn spring-boot:run
```

服务启动在 `http://localhost:8080/api`

### API接口列表

| 模块 | 路径 | 说明 |
|---|---|---|
| 认证 | POST /api/auth/login | 管理后台登录 |
| 操作员 | /api/operators | 操作员CRUD |
| 设备 | /api/devices | 设备CRUD + 绑定操作员 |
| 项目 | /api/projects | 项目CRUD |
| 检测记录 | /api/test-records | 检测记录CRUD |
| 平台消息 | /api/messages | 消息CRUD |
| 文章 | /api/articles | 文章CRUD |
| 食品分类 | /api/food-categories | 分类CRUD |
| 用户反馈 | /api/feedbacks | 反馈管理 |
| 系统设置 | /api/settings | 系统配置 |
| 设备报修 | /api/repairs | 报修管理 |
| 文件上传 | POST /api/upload | 图片上传 |
| 小程序 | /api/wx/* | 小程序端接口 |

---

## 三、前端管理后台 (Vue)

### 前置条件
- Node.js 18+

### 安装和启动
```bash
cd frontend
npm install
npm run dev
```

访问 `http://localhost:5173`

### 构建生产版本
```bash
npm run build
```

### 页面列表
- 登录页
- 操作员管理（列表/搜索/添加/编辑/删除）
- 设备管理（列表/筛选/添加/编辑/删除/绑定操作员）
- 项目管理
- 检测记录管理
- 平台消息
- 文章管理
- 食品分类
- 用户反馈
- 系统设置

---

## 四、微信小程序

### 导入步骤
1. 打开 **微信开发者工具**
2. 导入项目 → 选择 `miniprogram` 文件夹
3. AppID 填写你的小程序 AppID（或选择测试号）
4. 确定导入

### 修改后台地址
编辑 `miniprogram/app.js`，修改 `baseUrl` 为你的后台服务地址：
```javascript
globalData: {
  baseUrl: 'https://your-domain.com/api'
}
```

### 页面列表
- 登录（微信授权）
- 绑定手机号 + 国家选择
- 用户协议
- 设备管理（列表 + 状态标识）
- 设备报修（表单 + 图片上传）
- 报修成功
- 个人信息（查看/编辑）
- 消息列表 + 消息详情
- 系统设置
- 关于我们
- 意见反馈

### TabBar
- 检测（设备管理）
- 消息
- 我的
