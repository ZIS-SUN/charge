# 高校校园电动车智能充电平台

> 基于 Spring Boot + Vue 3 的校园充电桩管理系统（毕业设计项目）

## 📋 项目简介

本项目是一个完整的高校校园电动车智能充电平台，采用前后端分离架构，为校园电动车用户提供便捷的充电服务，为管理员提供高效的管理工具。

## ✨ 主要功能

### 用户端功能
- 🔐 用户注册/登录（JWT认证）
- 👤 个人信息管理
- 💰 钱包充值
- 🔌 查看充电站和充电桩
- ⚡ 开始/停止充电
- 📋 订单管理
- 💬 用户反馈

### 管理端功能
- 🔑 管理员登录
- 📊 数据统计仪表盘
- 👥 用户管理
- 🏢 充电站管理
- 🔌 充电桩管理
- 📝 订单管理
- 💵 费率管理
- 📮 反馈处理

## 🛠 技术栈

### 后端技术
- **框架**: Spring Boot 2.7.18
- **ORM**: MyBatis Plus 3.5.3.1
- **数据库**: MySQL 8.0
- **缓存**: Redis
- **认证**: JWT + BCrypt
- **文档**: Knife4j 3.0.3

### 前端技术
- **框架**: Vue 3 (Composition API)
- **UI库**: Element Plus
- **状态管理**: Pinia
- **路由**: Vue Router 4
- **HTTP**: Axios
- **图表**: ECharts
- **构建**: Vite

## 📁 项目结构

```
charge/
├── evcharge-backend/          # 后端项目
│   ├── src/
│   │   └── main/
│   │       ├── java/com/evcharge/
│   │       │   ├── controller/    # 控制器
│   │       │   ├── service/       # 服务层
│   │       │   ├── mapper/        # 数据访问层
│   │       │   ├── entity/        # 实体类
│   │       │   ├── dto/           # 数据传输对象
│   │       │   ├── common/        # 公共类
│   │       │   └── config/        # 配置类
│   │       └── resources/
│   │           ├── application.yml
│   │           └── sql/schema.sql
│   ├── pom.xml
│   └── README.md
│
├── evcharge-frontend/         # 前端项目
│   ├── src/
│   │   ├── views/            # 页面组件
│   │   ├── components/       # 公共组件
│   │   ├── api/              # API封装
│   │   ├── router/           # 路由配置
│   │   ├── store/            # 状态管理
│   │   └── utils/            # 工具类
│   ├── package.json
│   ├── vite.config.js
│   └── README.md
│
├── 测试数据.md                # 测试账号和数据说明
├── 前端.prd                   # 前端需求文档
├── 后端.prd                   # 后端需求文档
└── README.md                 # 项目说明（本文件）
```

## 🚀 快速开始

### 环境要求

- JDK 1.8+
- Maven 3.6+
- Node.js 16+
- MySQL 8.0+
- Redis 5.0+

### 1. 克隆项目

```bash
git clone https://github.com/ZIS-SUN/charge.git
cd charge
```

### 2. 数据库配置

```bash
# 创建数据库
mysql -u root -p -e "CREATE DATABASE evcharge DEFAULT CHARACTER SET utf8mb4;"

# 导入数据
mysql -u root -p evcharge < evcharge-backend/src/main/resources/sql/schema.sql
```

修改 `evcharge-backend/src/main/resources/application.yml` 中的数据库配置：
```yaml
spring:
  datasource:
    username: root
    password: 你的密码
```

### 3. 启动后端

```bash
cd evcharge-backend
mvn spring-boot:run
```

后端服务将运行在 http://localhost:8080  
API文档访问: http://localhost:8080/doc.html

### 4. 启动前端

```bash
cd evcharge-frontend
npm install
npm run dev
```

前端服务将运行在 http://localhost:3000

## 🔑 测试账号

详见 `测试数据.md` 文件

- **管理员**: admin / admin123
- **测试用户**: testuser001 / 123456

## 📊 数据库设计

系统包含 8 张核心数据表：

1. **user** - 用户表
2. **admin** - 管理员表
3. **station** - 充电站表
4. **pile** - 充电桩表
5. **order** - 充电订单表
6. **charge_rate** - 充电费率表
7. **recharge_record** - 充值记录表
8. **feedback** - 用户反馈表

详细结构见 `evcharge-backend/src/main/resources/sql/schema.sql`

## 🎯 核心业务流程

### 充电流程

1. 用户登录并选择充电站
2. 查看可用充电桩
3. 选择空闲充电桩开始充电
4. 系统创建订单并锁定充电桩
5. 用户结束充电
6. 系统计算费用并扣除余额
7. 释放充电桩供其他用户使用

### 费用计算

- 采用峰谷电价：
  - 峰时段 (8:00-22:00): 1.2元/度
  - 谷时段 (22:00-8:00): 0.6元/度

## 🔒 安全特性

- ✅ JWT Token 认证
- ✅ BCrypt 密码加密
- ✅ SQL 注入防护
- ✅ XSS 攻击防护
- ✅ 参数校验
- ✅ 事务一致性保障

## 📝 API 文档

启动后端后访问: http://localhost:8080/doc.html

系统使用 Knife4j 自动生成 API 文档，支持在线测试。

## 🎨 设计风格

前端采用鸿蒙设计理念：
- 主色调：绿色 (#00A870) - 环保、电动能源
- 辅助色：橙色 (#FF9500) - 充电状态提示
- 圆角卡片设计
- 柔和的过渡动画

## 📖 详细文档

- [后端开发文档](evcharge-backend/README.md)
- [前端开发文档](evcharge-frontend/README.md)
- [测试数据说明](测试数据.md)

## 🐛 问题反馈

如有问题或建议，欢迎提交 Issue。

## 📄 开源协议

MIT License

## 👨‍💻 作者

evcharge - 毕业设计项目

---

**注意**: 本项目仅供学习交流使用，生产环境部署前请修改默认密码和 JWT 密钥。

