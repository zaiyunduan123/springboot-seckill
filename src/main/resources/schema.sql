-- User table
CREATE TABLE sk_user (
    id BIGINT PRIMARY KEY,
    nickname VARCHAR(255) NOT NULL,
    password VARCHAR(32) DEFAULT NULL,
    salt VARCHAR(10) DEFAULT NULL,
    head VARCHAR(128) DEFAULT NULL,
    register_date TIMESTAMP DEFAULT NULL,
    last_login_date TIMESTAMP DEFAULT NULL,
    login_count INT DEFAULT 0
);

-- Goods table
CREATE TABLE sk_goods (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    goods_name VARCHAR(16) DEFAULT NULL,
    goods_title VARCHAR(64) DEFAULT NULL,
    goods_img VARCHAR(64) DEFAULT NULL,
    goods_detail LONGTEXT DEFAULT NULL,
    goods_price DECIMAL(10,2) DEFAULT '0.00',
    goods_stock INT DEFAULT 0
);

-- Seckill Goods table
CREATE TABLE sk_goods_seckill (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    goods_id BIGINT DEFAULT NULL,
    seckill_price DECIMAL(10,2) DEFAULT '0.00',
    stock_count INT DEFAULT 0,
    start_date TIMESTAMP DEFAULT NULL,
    end_date TIMESTAMP DEFAULT NULL,
    version INT DEFAULT 0
);

-- Order Info table
CREATE TABLE order_info (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    user_id BIGINT DEFAULT NULL,
    goods_id BIGINT DEFAULT NULL,
    delivery_addr_id BIGINT DEFAULT NULL,
    goods_name VARCHAR(16) DEFAULT NULL,
    goods_count INT DEFAULT 0,
    goods_price DECIMAL(10,2) DEFAULT '0.00',
    order_channel TINYINT DEFAULT 0 COMMENT '1-pc,2-android,3-ios',
    status TINYINT DEFAULT 0 COMMENT '0-new unpaid,1-paid,2-shipped,3-received,4-refunded,5-closed',
    create_date TIMESTAMP DEFAULT NULL,
    pay_date TIMESTAMP DEFAULT NULL
);

-- Seckill Order table
CREATE TABLE seckill_order (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    user_id BIGINT DEFAULT NULL,
    order_id BIGINT DEFAULT NULL,
    goods_id BIGINT DEFAULT NULL,
    UNIQUE KEY u_uid_gid (user_id, goods_id)
);

-- Insert test data
INSERT INTO sk_user (id, nickname, password, salt, register_date, login_count) VALUES
(13000000000, 'testUser', 'e10adc3949ba59abbe56e057f20f883e', '1a2b3c4d', NOW(), 1);

INSERT INTO sk_goods (goods_name, goods_title, goods_img, goods_detail, goods_price, goods_stock) VALUES
('iPhone X', 'Apple iPhone X (A1865) 64GB', '/img/iphonex.png', 'iPhone X details', 8388.00, 100),
('Huawei Meta10', 'Huawei Meta10 4GB+64GB', '/img/meta10.png', 'Huawei Meta10 details', 3999.00, 100);

INSERT INTO sk_goods_seckill (goods_id, seckill_price, stock_count, start_date, end_date, version) VALUES
(1, 0.01, 10, NOW(), DATEADD('DAY', 1, NOW()), 0),
(2, 0.01, 10, NOW(), DATEADD('DAY', 1, NOW()), 0);
