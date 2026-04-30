-- 创建数据库
CREATE DATABASE IF NOT EXISTS ems_system DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

USE ems_system;

-- 用户表
CREATE TABLE IF NOT EXISTS sys_user (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
    username VARCHAR(50) NOT NULL UNIQUE COMMENT '用户名',
    password VARCHAR(255) NOT NULL COMMENT '密码',
    nickname VARCHAR(50) COMMENT '昵称',
    phone VARCHAR(20) COMMENT '手机号',
    email VARCHAR(100) COMMENT '邮箱',
    status INT DEFAULT 1 COMMENT '状态：1-启用 0-禁用',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    deleted TINYINT DEFAULT 0 COMMENT '逻辑删除：0-未删除 1-已删除',
    INDEX idx_username (username),
    INDEX idx_status (status)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='用户表';

-- 角色表
CREATE TABLE IF NOT EXISTS sys_role (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
    role_name VARCHAR(50) NOT NULL COMMENT '角色名称',
    role_code VARCHAR(50) NOT NULL UNIQUE COMMENT '角色编码',
    description VARCHAR(255) COMMENT '描述',
    status INT DEFAULT 1 COMMENT '状态：1-启用 0-禁用',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    deleted TINYINT DEFAULT 0 COMMENT '逻辑删除：0-未删除 1-已删除',
    INDEX idx_role_code (role_code),
    INDEX idx_status (status)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='角色表';

-- 设备台账表
CREATE TABLE IF NOT EXISTS ems_equipment (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
    equipment_code VARCHAR(50) NOT NULL UNIQUE COMMENT '设备编码',
    equipment_name VARCHAR(100) NOT NULL COMMENT '设备名称',
    equipment_type VARCHAR(50) COMMENT '设备类型',
    model VARCHAR(100) COMMENT '型号',
    specification VARCHAR(255) COMMENT '规格',
    manufacturer VARCHAR(100) COMMENT '制造商',
    purchase_date DATE COMMENT '采购日期',
    purchase_price DECIMAL(12,2) COMMENT '采购价格',
    current_value DECIMAL(12,2) COMMENT '当前价值',
    depreciation_years INT COMMENT '折旧年限(年)',
    warranty_expiry DATE COMMENT '保修到期日期',
    location VARCHAR(255) COMMENT '存放位置',
    responsible_person VARCHAR(50) COMMENT '负责人',
    status VARCHAR(20) DEFAULT '正常' COMMENT '状态：正常/维修/停用/报废',
    description TEXT COMMENT '描述',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    deleted TINYINT DEFAULT 0 COMMENT '逻辑删除：0-未删除 1-已删除',
    INDEX idx_equipment_code (equipment_code),
    INDEX idx_equipment_name (equipment_name),
    INDEX idx_equipment_type (equipment_type),
    INDEX idx_status (status)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='设备台账表';

-- 维保计划表
CREATE TABLE IF NOT EXISTS ems_maintenance_plan (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
    equipment_id BIGINT COMMENT '设备ID',
    plan_code VARCHAR(50) NOT NULL UNIQUE COMMENT '计划编码',
    plan_name VARCHAR(100) NOT NULL COMMENT '计划名称',
    maintenance_type VARCHAR(50) COMMENT '维保类型：日常维护/定期保养/大修',
    cycle_days INT COMMENT '周期天数',
    last_maintenance_date DATE COMMENT '上次维保日期',
    next_maintenance_date DATE COMMENT '下次维保日期',
    responsible_person VARCHAR(50) COMMENT '负责人',
    status VARCHAR(20) DEFAULT '待执行' COMMENT '状态：待执行/执行中/已完成/已取消',
    description TEXT COMMENT '描述',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    deleted TINYINT DEFAULT 0 COMMENT '逻辑删除：0-未删除 1-已删除',
    INDEX idx_equipment_id (equipment_id),
    INDEX idx_plan_code (plan_code),
    INDEX idx_status (status),
    INDEX idx_next_maintenance_date (next_maintenance_date)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='维保计划表';

-- 故障报修表
CREATE TABLE IF NOT EXISTS ems_fault_repair (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
    equipment_id BIGINT COMMENT '设备ID',
    repair_code VARCHAR(50) NOT NULL UNIQUE COMMENT '报修编码',
    fault_description TEXT COMMENT '故障描述',
    fault_level VARCHAR(20) DEFAULT '一般' COMMENT '故障等级：一般/紧急/严重',
    reporter VARCHAR(50) COMMENT '报修人',
    report_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '报修时间',
    handler VARCHAR(50) COMMENT '处理人',
    handle_time DATETIME COMMENT '处理时间',
    handle_result TEXT COMMENT '处理结果',
    status VARCHAR(20) DEFAULT '待处理' COMMENT '状态：待处理/处理中/已完成/已取消',
    remark TEXT COMMENT '备注',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    deleted TINYINT DEFAULT 0 COMMENT '逻辑删除：0-未删除 1-已删除',
    INDEX idx_equipment_id (equipment_id),
    INDEX idx_repair_code (repair_code),
    INDEX idx_status (status),
    INDEX idx_report_time (report_time)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='故障报修表';

-- 备件管理表
CREATE TABLE IF NOT EXISTS ems_spare_part (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
    part_code VARCHAR(50) NOT NULL UNIQUE COMMENT '备件编码',
    part_name VARCHAR(100) NOT NULL COMMENT '备件名称',
    part_type VARCHAR(50) COMMENT '备件类型',
    model VARCHAR(100) COMMENT '型号',
    specification VARCHAR(255) COMMENT '规格',
    unit VARCHAR(20) COMMENT '单位',
    stock_quantity INT DEFAULT 0 COMMENT '库存数量',
    min_stock INT DEFAULT 0 COMMENT '最小库存',
    max_stock INT DEFAULT 0 COMMENT '最大库存',
    unit_price DECIMAL(12,2) COMMENT '单价',
    supplier VARCHAR(100) COMMENT '供应商',
    location VARCHAR(255) COMMENT '存放位置',
    status VARCHAR(20) DEFAULT '正常' COMMENT '状态：正常/缺货/停用',
    description TEXT COMMENT '描述',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    update_time DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    deleted TINYINT DEFAULT 0 COMMENT '逻辑删除：0-未删除 1-已删除',
    INDEX idx_part_code (part_code),
    INDEX idx_part_name (part_name),
    INDEX idx_part_type (part_type),
    INDEX idx_status (status)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='备件管理表';

-- 折旧统计表
CREATE TABLE IF NOT EXISTS ems_depreciation_stat (
    id BIGINT PRIMARY KEY AUTO_INCREMENT COMMENT '主键ID',
    equipment_id BIGINT COMMENT '设备ID',
    equipment_name VARCHAR(100) COMMENT '设备名称',
    equipment_code VARCHAR(50) COMMENT '设备编码',
    stat_year VARCHAR(10) COMMENT '统计年份',
    stat_month VARCHAR(10) COMMENT '统计月份',
    original_value DECIMAL(12,2) COMMENT '原值',
    accumulated_depreciation DECIMAL(12,2) COMMENT '累计折旧',
    current_value DECIMAL(12,2) COMMENT '当前价值',
    monthly_depreciation DECIMAL(12,2) COMMENT '本月折旧',
    yearly_depreciation DECIMAL(12,2) COMMENT '本年折旧',
    stat_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '统计时间',
    create_time DATETIME DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    deleted TINYINT DEFAULT 0 COMMENT '逻辑删除：0-未删除 1-已删除',
    INDEX idx_equipment_id (equipment_id),
    INDEX idx_equipment_code (equipment_code),
    INDEX idx_stat_year (stat_year),
    INDEX idx_stat_month (stat_month)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='折旧统计表';

-- 初始化角色数据
INSERT INTO sys_role (role_name, role_code, description, status) VALUES
('超级管理员', 'SUPER_ADMIN', '系统最高权限管理员', 1),
('管理员', 'ADMIN', '系统管理员', 1),
('普通用户', 'USER', '普通用户', 1);

-- 初始化管理员账号(密码: 123456，BCrypt加密)
INSERT INTO sys_user (username, password, nickname, phone, email, status) VALUES
('admin', '$2a$10$.qkbukzzX21Dgbpw3LkqPu2N9j4m5h3g2f1e0d9c8b7a6s5d4f3e2d1c0b9a8', '管理员', '13800138000', 'admin@ems.com', 1);
