-- ============================================================
-- my-diary 数据库初始化脚本
-- 使用方式：在本地或服务器的 MySQL 中手动执行一次
--   mysql -uroot -p < db/init.sql
-- ============================================================

CREATE DATABASE IF NOT EXISTS my_diary
    DEFAULT CHARACTER SET utf8mb4
    COLLATE utf8mb4_general_ci;

USE my_diary;

-- TODO: 业务表 DDL 后续添加在此处
