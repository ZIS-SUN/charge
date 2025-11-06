-- 高校校园电动车智能充电平台数据库
-- 数据库名称: evcharge

CREATE DATABASE IF NOT EXISTS evcharge DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE evcharge;

-- 1. 用户表
CREATE TABLE IF NOT EXISTS `user` (
  `id` BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
  `username` VARCHAR(50) UNIQUE NOT NULL COMMENT '用户名',
  `password` VARCHAR(128) NOT NULL COMMENT '密码（加密）',
  `real_name` VARCHAR(50) COMMENT '真实姓名',
  `phone` VARCHAR(20) COMMENT '手机号',
  `email` VARCHAR(100) COMMENT '邮箱',
  `balance` DECIMAL(10,2) DEFAULT 0 COMMENT '账户余额',
  `status` TINYINT DEFAULT 1 COMMENT '状态：1-正常 0-禁用',
  `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  INDEX idx_username (`username`),
  INDEX idx_phone (`phone`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户表';

-- 2. 管理员表
CREATE TABLE IF NOT EXISTS `admin` (
  `id` BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
  `username` VARCHAR(50) UNIQUE NOT NULL COMMENT '用户名',
  `password` VARCHAR(128) NOT NULL COMMENT '密码（加密）',
  `real_name` VARCHAR(50) COMMENT '真实姓名',
  `role` VARCHAR(20) DEFAULT 'admin' COMMENT '角色',
  `status` TINYINT DEFAULT 1 COMMENT '状态：1-正常 0-禁用',
  `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  INDEX idx_username (`username`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='管理员表';

-- 3. 充电站表
CREATE TABLE IF NOT EXISTS `station` (
  `id` BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
  `name` VARCHAR(100) NOT NULL COMMENT '充电站名称',
  `location` VARCHAR(200) NOT NULL COMMENT '位置',
  `total_piles` INT NOT NULL COMMENT '总桩数',
  `available_piles` INT DEFAULT 0 COMMENT '可用桩数',
  `status` TINYINT DEFAULT 1 COMMENT '状态：1-正常 0-维护',
  `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  INDEX idx_status (`status`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='充电站表';

-- 4. 充电桩表
CREATE TABLE IF NOT EXISTS `pile` (
  `id` BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
  `station_id` BIGINT NOT NULL COMMENT '所属充电站ID',
  `code` VARCHAR(50) UNIQUE NOT NULL COMMENT '充电桩编号',
  `status` VARCHAR(20) DEFAULT '空闲' COMMENT '状态：空闲/充电中/维护',
  `power` DECIMAL(5,2) DEFAULT 3.5 COMMENT '功率(kW)',
  `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  INDEX idx_station (`station_id`),
  INDEX idx_status (`status`),
  INDEX idx_code (`code`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='充电桩表';

-- 5. 充电订单表
CREATE TABLE IF NOT EXISTS `order` (
  `id` BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
  `order_no` VARCHAR(32) UNIQUE NOT NULL COMMENT '订单号',
  `user_id` BIGINT NOT NULL COMMENT '用户ID',
  `pile_id` BIGINT NOT NULL COMMENT '充电桩ID',
  `station_id` BIGINT NOT NULL COMMENT '充电站ID',
  `start_time` DATETIME COMMENT '开始时间',
  `end_time` DATETIME COMMENT '结束时间',
  `power_used` DECIMAL(10,2) DEFAULT 0 COMMENT '用电量(kWh)',
  `price` DECIMAL(10,2) DEFAULT 0 COMMENT '费用',
  `status` VARCHAR(20) DEFAULT '未开始' COMMENT '状态：未开始/充电中/已完成/已取消',
  `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  INDEX idx_order_no (`order_no`),
  INDEX idx_user (`user_id`),
  INDEX idx_pile (`pile_id`),
  INDEX idx_status (`status`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='充电订单表';

-- 6. 充电费率表
CREATE TABLE IF NOT EXISTS `charge_rate` (
  `id` BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
  `time_period` VARCHAR(20) NOT NULL COMMENT '时段：峰/平/谷',
  `price_per_kwh` DECIMAL(5,2) NOT NULL COMMENT '每度电价格',
  `start_hour` INT COMMENT '开始小时',
  `end_hour` INT COMMENT '结束小时',
  `status` TINYINT DEFAULT 1 COMMENT '状态：1-启用 0-禁用',
  `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  INDEX idx_time_period (`time_period`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='充电费率表';

-- 7. 钱包充值记录表
CREATE TABLE IF NOT EXISTS `recharge_record` (
  `id` BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
  `user_id` BIGINT NOT NULL COMMENT '用户ID',
  `amount` DECIMAL(10,2) NOT NULL COMMENT '充值金额',
  `method` VARCHAR(20) COMMENT '支付方式：支付宝/微信',
  `status` VARCHAR(20) DEFAULT '成功' COMMENT '状态：成功/失败',
  `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  INDEX idx_user (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='钱包充值记录表';

-- 8. 用户反馈表
CREATE TABLE IF NOT EXISTS `feedback` (
  `id` BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
  `user_id` BIGINT NOT NULL COMMENT '用户ID',
  `content` TEXT NOT NULL COMMENT '反馈内容',
  `reply` TEXT COMMENT '回复内容',
  `status` VARCHAR(20) DEFAULT '待处理' COMMENT '状态：待处理/已处理',
  `create_time` DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
  INDEX idx_user (`user_id`),
  INDEX idx_status (`status`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户反馈表';

-- 初始化测试数据
-- 管理员账号 (密码：admin123，BCrypt加密)
INSERT INTO `admin` (`username`, `password`, `real_name`, `role`) VALUES 
('admin', '$2a$10$xt3mbFmZob8Q6xO64h4E2OJUoJppwOGUYyKNd6rmB0nM4tBRyaB6C', '系统管理员', 'admin');

-- 充电站测试数据
INSERT INTO `station` (`name`, `location`, `total_piles`, `available_piles`, `status`) VALUES 
('南区停车场充电站', '南区食堂旁', 10, 10, 1),
('北区宿舍楼充电站', '北区1号宿舍楼下', 8, 8, 1),
('东区教学楼充电站', '东区图书馆后方', 12, 12, 1);

-- 充电桩测试数据
INSERT INTO `pile` (`station_id`, `code`, `status`, `power`) VALUES 
(1, 'P001', '空闲', 3.5),
(1, 'P002', '空闲', 3.5),
(1, 'P003', '空闲', 3.5),
(2, 'P004', '空闲', 3.5),
(2, 'P005', '空闲', 3.5),
(3, 'P006', '空闲', 3.5);

-- 充电费率测试数据
INSERT INTO `charge_rate` (`time_period`, `price_per_kwh`, `start_hour`, `end_hour`, `status`) VALUES 
('峰', 1.2, 8, 22, 1),
('谷', 0.6, 22, 8, 1);
