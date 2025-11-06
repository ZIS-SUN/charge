# 高校校园电动车智能充电平台 - 前端

基于 Vue 3 + Element Plus 的校园充电平台前端系统，采用鸿蒙设计风格。

## 技术栈

- Vue 3 (Composition API)
- Vue Router 4
- Pinia (状态管理)
- Element Plus (UI组件库)
- Axios (HTTP客户端)
- ECharts (数据可视化)
- Sass (CSS预处理器)
- Vite (构建工具)

## 设计风格

采用鸿蒙设计理念，特点如下：

- **主色系**: 绿色 (#00A870) - 代表环保、电动能源
- **辅助色**: 橙色 (#FF9500) - 警示、充电中状态
- **避免使用**: 蓝色和紫色
- **中性色**: 黑白灰系列
- **设计元素**:
  - 圆角卡片设计
  - 柔和的阴影效果
  - 自然的过渡动画
  - 清晰的层次结构

## 项目结构

```
evcharge-frontend/
├── src/
│   ├── api/              # API接口封装
│   │   ├── auth.js       # 认证相关
│   │   ├── station.js    # 充电站相关
│   │   ├── pile.js       # 充电桩相关
│   │   ├── order.js      # 订单相关
│   │   ├── user.js       # 用户相关
│   │   ├── feedback.js   # 反馈相关
│   │   └── admin.js      # 管理端相关
│   ├── assets/           # 静态资源
│   │   └── styles/
│   │       └── theme.scss # 主题配置
│   ├── components/       # 公共组件
│   │   ├── StationCard.vue
│   │   ├── PileStatus.vue
│   │   └── RechargeDialog.vue
│   ├── router/           # 路由配置
│   │   └── index.js
│   ├── store/            # Pinia状态管理
│   │   ├── user.js       # 用户状态
│   │   ├── station.js    # 充电站状态
│   │   └── order.js      # 订单状态
│   ├── views/            # 页面组件
│   │   ├── user/         # 用户端页面
│   │   └── admin/        # 管理端页面
│   ├── utils/            # 工具类
│   │   └── request.js    # Axios封装
│   ├── App.vue
│   └── main.js
├── index.html
├── package.json
├── vite.config.js
└── README.md
```

## 功能模块

### 用户端功能

1. **用户认证**
   - 登录/注册
   - JWT Token认证

2. **充电站管理**
   - 查看充电站列表
   - 查看充电站详情
   - 查看充电桩状态

3. **充电功能**
   - 选择充电桩开始充电
   - 实时显示充电状态
   - 结束充电并查看账单

4. **订单管理**
   - 查看充电历史订单
   - 订单状态筛选
   - 订单详情查看

5. **钱包功能**
   - 查看账户余额
   - 在线充值
   - 充值记录查询

6. **反馈中心**
   - 提交意见反馈
   - 查看反馈回复

7. **个人中心**
   - 个人信息管理
   - 修改密码
   - 使用统计

### 管理端功能

1. **仪表盘**
   - 充电量统计图表
   - 订单数量趋势
   - 收益统计
   - 充电桩使用率

2. **用户管理**
   - 用户列表查询
   - 用户状态管理

3. **充电站管理**
   - 充电站增删改查
   - 充电站信息维护

4. **充电桩管理**
   - 充电桩列表
   - 状态修改（空闲/维护/离线）

5. **订单管理**
   - 查看所有订单
   - 订单统计分析

6. **费率管理**
   - 峰谷平电价设置
   - 费率调整

7. **反馈管理**
   - 查看用户反馈
   - 回复用户反馈

## 安装和运行

### 环境要求

- Node.js >= 16
- npm >= 8

### 安装依赖

```bash
cd evcharge-frontend
npm install
```

### 开发模式

```bash
npm run dev
```

访问 http://localhost:3000

### 生产构建

```bash
npm run build
```

### 预览生产构建

```bash
npm run preview
```

## API配置

后端API默认地址配置在 `vite.config.js` 中：

```javascript
server: {
  proxy: {
    '/api': {
      target: 'http://localhost:8080',  // 修改为实际后端地址
      changeOrigin: true
    }
  }
}
```

## 路由守卫

系统实现了基于JWT的路由守卫：

- 未登录用户自动跳转到登录页
- 管理员权限检查
- Token过期自动跳转登录

## 主题定制

主题配置文件：`src/assets/styles/theme.scss`

可以修改以下变量来定制主题：

```scss
:root {
  --primary-color: #00A870;      // 主色
  --success-color: #34C759;      // 成功色
  --warning-color: #FF9500;      // 警告色
  --danger-color: #FF3B30;       // 危险色
  // ... 更多配置
}
```

## 鸿蒙设计特点应用

1. **色彩运用**
   - 主要使用绿色作为品牌色，符合环保主题
   - 橙色用于充电中等警示状态
   - 避免使用蓝色和紫色

2. **圆角设计**
   - 卡片: 12px
   - 按钮: 8px
   - 大卡片: 16-24px

3. **阴影层次**
   - 小阴影: 0 2px 8px rgba(0, 0, 0, 0.06)
   - 中阴影: 0 4px 16px rgba(0, 0, 0, 0.08)
   - 大阴影: 0 8px 24px rgba(0, 0, 0, 0.12)

4. **动画效果**
   - 过渡时间: 0.3s
   - 缓动函数: ease
   - hover效果: translateY(-2px)

## 浏览器兼容性

- Chrome >= 90
- Firefox >= 88
- Safari >= 14
- Edge >= 90

## 待实现功能

管理端部分页面需要继续开发：
- 管理端布局组件
- 仪表盘（包含ECharts图表）
- 用户管理页面
- 充电站管理页面
- 充电桩管理页面
- 订单管理页面
- 费率管理页面
- 反馈管理页面

## 注意事项

1. 开发前请确保后端服务已启动
2. 首次登录需要先注册账号
3. 管理员账号需要在数据库中手动设置role为ADMIN
4. 充电功能需要后端支持订单状态轮询
5. 支付功能为模拟实现，实际项目需接入真实支付平台

## 联系方式

如有问题请联系开发团队。
