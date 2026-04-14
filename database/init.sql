-- ============================================
-- 粮食检测平台 数据库初始化脚本
-- ============================================

CREATE DATABASE IF NOT EXISTS grain_test DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE grain_test;

-- 1. 系统用户表 (管理员/操作员)
CREATE TABLE sys_user (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50) NOT NULL UNIQUE COMMENT '登录账号',
    password VARCHAR(255) NOT NULL COMMENT '密码(BCrypt)',
    real_name VARCHAR(50) COMMENT '真实姓名',
    phone VARCHAR(20) COMMENT '手机号',
    avatar VARCHAR(500) COMMENT '头像URL',
    role VARCHAR(20) NOT NULL DEFAULT 'operator' COMMENT '角色: admin/operator',
    unit_name VARCHAR(100) COMMENT '所属单位',
    status TINYINT NOT NULL DEFAULT 1 COMMENT '状态: 0禁用 1启用',
    created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_phone (phone),
    INDEX idx_role (role)
) COMMENT '系统用户表';

-- 2. 微信用户表
CREATE TABLE wx_user (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    openid VARCHAR(100) NOT NULL UNIQUE COMMENT '微信openid',
    unionid VARCHAR(100) COMMENT '微信unionid',
    nickname VARCHAR(100) COMMENT '用户昵称',
    avatar VARCHAR(500) COMMENT '头像',
    real_name VARCHAR(50) COMMENT '真实姓名',
    phone VARCHAR(20) COMMENT '手机号',
    unit_name VARCHAR(100) COMMENT '所属单位',
    country_code VARCHAR(10) DEFAULT '+86' COMMENT '国家代码',
    status TINYINT NOT NULL DEFAULT 1 COMMENT '状态: 0禁用 1启用',
    created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_openid (openid),
    INDEX idx_phone (phone)
) COMMENT '微信用户表';

-- 3. 设备表
CREATE TABLE device (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    device_code VARCHAR(50) NOT NULL UNIQUE COMMENT '设备编号',
    device_name VARCHAR(100) NOT NULL COMMENT '设备名称',
    device_model VARCHAR(50) COMMENT '设备型号',
    status VARCHAR(20) NOT NULL DEFAULT 'normal' COMMENT '状态: normal/abnormal',
    bound_unit VARCHAR(100) COMMENT '绑定单位',
    purchase_date DATE COMMENT '购买日期',
    warranty_date DATE COMMENT '保修截止日期',
    remark VARCHAR(500) COMMENT '备注',
    created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_device_code (device_code),
    INDEX idx_status (status)
) COMMENT '设备表';

-- 4. 设备-操作员关联表
CREATE TABLE device_operator (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    device_id BIGINT NOT NULL COMMENT '设备ID',
    operator_id BIGINT NOT NULL COMMENT '操作员ID(sys_user)',
    created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    UNIQUE KEY uk_device_operator (device_id, operator_id),
    INDEX idx_device_id (device_id),
    INDEX idx_operator_id (operator_id)
) COMMENT '设备-操作员关联表';

-- 5. 设备报修表
CREATE TABLE device_repair (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    device_id BIGINT COMMENT '设备ID',
    user_name VARCHAR(50) NOT NULL COMMENT '报修人姓名',
    phone VARCHAR(20) COMMENT '联系电话',
    province VARCHAR(50) COMMENT '省',
    city VARCHAR(50) COMMENT '市',
    district VARCHAR(50) COMMENT '区',
    address VARCHAR(200) COMMENT '详细地址',
    problem_desc VARCHAR(500) NOT NULL COMMENT '问题描述',
    images VARCHAR(2000) COMMENT '问题截图(JSON数组)',
    status VARCHAR(20) NOT NULL DEFAULT 'pending' COMMENT '状态: pending/processing/resolved',
    wx_user_id BIGINT COMMENT '微信用户ID',
    created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_status (status),
    INDEX idx_wx_user_id (wx_user_id)
) COMMENT '设备报修表';

-- 6. 项目表
CREATE TABLE project (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    project_name VARCHAR(100) NOT NULL COMMENT '项目名称',
    project_code VARCHAR(50) COMMENT '项目编号',
    description VARCHAR(500) COMMENT '项目描述',
    status VARCHAR(20) NOT NULL DEFAULT 'active' COMMENT '状态: active/inactive',
    created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) COMMENT '项目表';

-- 7. 检测记录表
CREATE TABLE test_record (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    record_code VARCHAR(50) NOT NULL UNIQUE COMMENT '记录编号',
    device_id BIGINT COMMENT '设备ID',
    project_id BIGINT COMMENT '项目ID',
    operator_id BIGINT COMMENT '操作员ID',
    sample_name VARCHAR(100) COMMENT '样品名称',
    food_category_id BIGINT COMMENT '食品分类ID',
    test_item VARCHAR(100) COMMENT '检测项目',
    test_result VARCHAR(200) COMMENT '检测结果',
    test_value DECIMAL(10,4) COMMENT '检测值',
    unit VARCHAR(20) COMMENT '单位',
    standard_value VARCHAR(100) COMMENT '标准值',
    conclusion VARCHAR(20) COMMENT '结论: qualified/unqualified',
    test_time DATETIME COMMENT '检测时间',
    remark VARCHAR(500) COMMENT '备注',
    created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_record_code (record_code),
    INDEX idx_device_id (device_id),
    INDEX idx_project_id (project_id),
    INDEX idx_test_time (test_time)
) COMMENT '检测记录表';

-- 8. 食品分类表
CREATE TABLE food_category (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    parent_id BIGINT DEFAULT 0 COMMENT '父分类ID',
    category_name VARCHAR(50) NOT NULL COMMENT '分类名称',
    sort_order INT DEFAULT 0 COMMENT '排序',
    status TINYINT NOT NULL DEFAULT 1 COMMENT '状态: 0禁用 1启用',
    created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_parent_id (parent_id)
) COMMENT '食品分类表';

-- 9. 文章表
CREATE TABLE article (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    title VARCHAR(200) NOT NULL COMMENT '标题',
    content LONGTEXT COMMENT '内容',
    cover_image VARCHAR(500) COMMENT '封面图',
    author VARCHAR(50) COMMENT '作者',
    category VARCHAR(50) COMMENT '分类',
    view_count INT DEFAULT 0 COMMENT '阅读数',
    status VARCHAR(20) NOT NULL DEFAULT 'draft' COMMENT '状态: draft/published/offline',
    published_at DATETIME COMMENT '发布时间',
    created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_status (status),
    INDEX idx_category (category)
) COMMENT '文章表';

-- 10. 平台消息表
CREATE TABLE platform_message (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    title VARCHAR(200) NOT NULL COMMENT '消息标题',
    content LONGTEXT COMMENT '消息内容',
    cover_image VARCHAR(500) COMMENT '封面图',
    msg_type VARCHAR(20) DEFAULT 'system' COMMENT '消息类型: system/notice/activity',
    target_type VARCHAR(20) DEFAULT 'all' COMMENT '目标: all/user',
    status VARCHAR(20) NOT NULL DEFAULT 'draft' COMMENT '状态: draft/published',
    published_at DATETIME COMMENT '发布时间',
    created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_msg_type (msg_type),
    INDEX idx_status (status)
) COMMENT '平台消息表';

-- 11. 用户消息已读记录
CREATE TABLE user_message_read (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    wx_user_id BIGINT NOT NULL COMMENT '微信用户ID',
    message_id BIGINT NOT NULL COMMENT '消息ID',
    read_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    UNIQUE KEY uk_user_message (wx_user_id, message_id)
) COMMENT '用户消息已读记录';

-- 12. 用户反馈表
CREATE TABLE user_feedback (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    wx_user_id BIGINT COMMENT '微信用户ID',
    feedback_type VARCHAR(20) NOT NULL DEFAULT 'bug' COMMENT '类型: bug/suggestion',
    content VARCHAR(500) NOT NULL COMMENT '反馈内容',
    images VARCHAR(2000) COMMENT '截图(JSON数组)',
    status VARCHAR(20) NOT NULL DEFAULT 'pending' COMMENT '状态: pending/processing/resolved',
    reply VARCHAR(500) COMMENT '回复',
    created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    INDEX idx_status (status),
    INDEX idx_wx_user_id (wx_user_id)
) COMMENT '用户反馈表';

-- 13. 系统配置表
CREATE TABLE system_config (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    config_key VARCHAR(50) NOT NULL UNIQUE COMMENT '配置键',
    config_value TEXT COMMENT '配置值',
    config_desc VARCHAR(200) COMMENT '配置说明',
    created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP,
    updated_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
) COMMENT '系统配置表';

-- ============================================
-- 初始数据
-- ============================================

-- 管理员账号 (密码: admin123, BCrypt加密)
INSERT INTO sys_user (username, password, real_name, phone, role, unit_name, status)
VALUES ('admin', '$2a$12$jqfQTM7Q2i9sOUTS8kB.nu5MzhVmBrxn71xKqVxJZSsxaXM/.wvI.', '系统管理员', '18910815587', 'admin', '新粮生物', 1);

-- 默认系统配置
INSERT INTO system_config (config_key, config_value, config_desc) VALUES
('company_name', '新粮生物', '公司名称'),
('company_wechat', 'XXXXX', '关注微信'),
('company_email', '1234567@163.com', '公司邮箱'),
('company_phone', '010-12345678', '联系电话'),
('company_address', '北京市海淀区中关村东路财智大厦', '详细地址'),
('service_hours', '09:00~20:00', '客服工作时间'),
('user_agreement', '本应用非常重视用户隐私政策并严格遵守相关的法律规定...', '用户协议');

-- 默认食品分类
INSERT INTO food_category (parent_id, category_name, sort_order) VALUES
(0, '谷物类', 1),
(0, '豆类', 2),
(0, '油料类', 3),
(0, '薯类', 4),
(0, '其他', 5);
