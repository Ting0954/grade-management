-- =============================================================
-- 实验二 JSP/Servlet MVC 与 JDBC CRUD 实践
-- 学生成绩查询业务域：数据库初始化脚本
-- 适用：MySQL 5.6 / 8.x，字符集 utf8mb4，存储引擎 InnoDB
-- 执行：mysql -u root -p < score.sql
-- =============================================================

CREATE DATABASE IF NOT EXISTS score_db
    DEFAULT CHARACTER SET utf8mb4
    COLLATE utf8mb4_general_ci;

USE score_db;

-- 重建成绩表（重复执行时先删除，保证脚本可重复运行）
DROP TABLE IF EXISTS score;

CREATE TABLE score (
    id           BIGINT       NOT NULL AUTO_INCREMENT COMMENT '主键ID',
    student_name VARCHAR(50)  NOT NULL                COMMENT '学生姓名',
    course_name  VARCHAR(100) NOT NULL                COMMENT '课程名称',
    score        DECIMAL(5,2) NOT NULL                COMMENT '成绩，取值范围 0.00-100.00',
    create_time  DATETIME     NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    PRIMARY KEY (id)
) ENGINE = InnoDB DEFAULT CHARSET = utf8mb4 COMMENT = '学生成绩表';

-- 至少 2 组测试数据，这里准备 3 组
INSERT INTO score (student_name, course_name, score) VALUES
    ('母函嫣', 'Java EE企业级开发', 95.50),
    ('李明',   '数据库原理',       88.00),
    ('王小红', 'Web前端开发',      92.00);

-- 验证：
-- SELECT * FROM score;
-- DESC score;
