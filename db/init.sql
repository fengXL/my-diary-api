-- ============================================================
-- my-diary 数据库初始化脚本
-- 使用方式：在本地或服务器的 MySQL 中手动执行一次
--   mysql -uroot -p < db/init.sql
-- ============================================================

CREATE DATABASE IF NOT EXISTS my_diary
    DEFAULT CHARACTER SET utf8mb4
    COLLATE utf8mb4_general_ci;

USE my_diary;

-- ============================================================
-- 用户表（登录认证模块）
-- ============================================================
CREATE TABLE IF NOT EXISTS `user` (
    `id`          BIGINT       NOT NULL AUTO_INCREMENT COMMENT '用户ID',
    `username`    VARCHAR(20)  NOT NULL COMMENT '用户名（登录账号）',
    `password`    VARCHAR(100) NOT NULL COMMENT '密码（BCrypt 密文，60字符，留余量）',
    `nickname`    VARCHAR(20)  DEFAULT NULL COMMENT '昵称（注册时默认同用户名）',
    `create_time` DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    `update_time` DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    PRIMARY KEY (`id`),
    UNIQUE KEY `uk_username` (`username`)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4 COMMENT = '用户表';

