# 高校校园电动车智能充电平台 - 后端

## 项目简介

这是一个基于Spring Boot开发的高校校园电动车智能充电平台后端项目，为毕业设计项目提供完整的后端API支持。

## 技术栈

- **核心框架**: Spring Boot 2.7.18
- **ORM框架**: MyBatis Plus 3.5.3.1
- **数据库**: MySQL 8.0
- **缓存**: Redis
- **安全认证**: JWT + BCrypt
- **API文档**: Knife4j 3.0.3
- **工具库**: Lombok, Hutool, Validation

## 功能模块

### 用户端功能
- ✅ 用户注册/登录
- ✅ 个人信息管理
- ✅ 钱包充值
- ✅ 查看充电站和充电桩
- ✅ 开始/停止充电
- ✅ 订单管理
- ✅ 用户反馈

### 管理端功能
- ✅ 管理员登录
- ✅ 数据统计仪表盘
- ✅ 用户管理
- ✅ 充电站管理
- ✅ 充电桩管理
- ✅ 订单管理
- ✅ 费率管理
- ✅ 反馈处理

## 快速开始

### 1. 环境要求

- JDK 1.8+
- Maven 3.6+
- MySQL 8.0+
- Redis 5.0+

### 2. 数据库配置

1. 创建数据库：
```sql
CREATE DATABASE evcharge DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

2. 执行SQL脚本：
```bash
mysql -u root -p evcharge < src/main/resources/sql/schema.sql
```

### 3. 修改配置

编辑 `src/main/resources/application.yml`，修改数据库和Redis配置：

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/evcharge?useUnicode=true&characterEncoding=utf8&useSSL=false&serverTimezone=Asia/Shanghai
    username: root
    password: 你的密码
  redis:
    host: localhost
    port: 6379
```

### 4. 启动项目

```bash
# 使用Maven启动
mvn spring-boot:run

# 或者先打包再运行
mvn clean package
java -jar target/evcharge-backend-1.0.0.jar
```

### 5. 访问接口文档

启动成功后，访问：http://localhost:8080/doc.html

## 项目结构

```
evcharge-backend/
├── src/main/java/com/evcharge/
│   ├── controller/          # 控制器层
│   │   ├── admin/          # 管理端控制器
│   │   ├── AuthController.java
│   │   ├── UserController.java
│   │   ├── StationController.java
│   │   ├── OrderController.java
│   │   ├── BalanceController.java
│   │   └── FeedbackController.java
│   ├── service/            # 业务逻辑层
│   ├── mapper/             # 数据访问层
│   ├── entity/             # 实体类
│   ├── dto/                # 数据传输对象
│   ├── common/             # 公共类
│   ├── config/             # 配置类
│   ├── interceptor/        # 拦截器
│   ├── handler/            # 处理器
│   ├── util/               # 工具类
│   └── exception/          # 异常类
├── src/main/resources/
│   ├── application.yml     # 配置文件
│   └── sql/               # SQL脚本
├── pom.xml                # Maven配置
└── README.md              # 项目说明
```

## API接口说明

### 用户端接口

| 模块   | 方法   | URL                        | 说明       |
|------|------|----------------------------|----------|
| 认证   | POST | `/api/auth/register`       | 用户注册     |
| 认证   | POST | `/api/auth/login`          | 用户登录     |
| 用户   | GET  | `/api/user/profile`        | 获取个人信息   |
| 钱包   | POST | `/api/balance/recharge`    | 钱包充值     |
| 充电站  | GET  | `/api/stations`            | 查看充电站列表  |
| 充电站  | GET  | `/api/stations/{id}/piles` | 查看充电桩列表  |
| 订单   | POST | `/api/orders/start`        | 开始充电     |
| 订单   | POST | `/api/orders/stop`         | 停止充电     |
| 订单   | GET  | `/api/orders/my`           | 我的订单     |
| 反馈   | POST | `/api/feedback`            | 提交用户反馈   |

### 管理端接口

| 模块    | 方法      | URL                          | 说明       |
|-------|---------|------------------------------|----------|
| 认证    | POST    | `/admin/auth/login`          | 管理员登录    |
| 仪表盘   | GET     | `/admin/dashboard/stats`     | 获取统计数据   |
| 用户管理  | GET     | `/admin/users`               | 分页查询用户   |
| 用户管理  | PUT     | `/admin/users/{id}/status`   | 更新用户状态   |
| 充电站管理 | GET     | `/admin/stations`            | 分页查询充电站  |
| 充电站管理 | POST    | `/admin/stations`            | 新增充电站    |
| 充电站管理 | PUT     | `/admin/stations/{id}`       | 更新充电站    |
| 充电站管理 | DELETE  | `/admin/stations/{id}`       | 删除充电站    |
| 充电桩管理 | PUT     | `/admin/piles/{id}/status`   | 更新充电桩状态  |
| 订单管理  | GET     | `/admin/orders`              | 分页查询订单   |
| 费率管理  | GET/PUT | `/admin/rates`               | 查询/更新费率  |
| 反馈管理  | GET     | `/admin/feedback`            | 分页查询反馈   |
| 反馈管理  | PUT     | `/admin/feedback/{id}/reply` | 回复反馈     |

## 默认账号

### 管理员账号
- 用户名: `admin`
- 密码: `admin123`

## 开发进度

- [x] 第1-2周: 框架搭建、注册登录、JWT认证
- [x] 第3-4周: 充电桩、充电站、订单模块
- [x] 第5-6周: 钱包与充值、后台管理
- [x] 第7周: 仪表盘与数据导出
- [ ] 第8周: 测试与部署

## 注意事项

1. 首次运行前请确保MySQL和Redis服务已启动
2. 数据库密码需要根据实际情况修改
3. JWT密钥建议在生产环境中修改
4. 接口调用需要在请求头中携带Token（除登录注册接口外）
   ```
   Authorization: Bearer {token}
   ```

## 核心业务逻辑

### 充电流程

1. 用户选择充电桩，调用开始充电接口
2. 系统检查充电桩状态和用户余额
3. 创建订单，更新充电桩状态为"充电中"
4. 用户充电完成后调用停止充电接口
5. 系统计算费用并扣除余额
6. 更新订单状态，释放充电桩

### 费用计算

当前采用简化计算方式：1元/度电

可以根据时段（峰/平/谷）进行差异化定价，在`charge_rate`表中配置。

## 技术亮点

1. ✨ RESTful API设计规范
2. ✨ JWT无状态认证
3. ✨ 全局异常处理
4. ✨ 参数校验
5. ✨ 统一响应格式
6. ✨ 接口文档自动生成
7. ✨ 事务管理
8. ✨ 密码加密存储

## 联系方式

- 项目作者: evcharge
- 创建时间: 2025-11-05
- 项目性质: 毕业设计项目

## 开源协议

MIT License



