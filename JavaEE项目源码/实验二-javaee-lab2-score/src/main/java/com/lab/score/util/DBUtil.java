package com.lab.score.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * JDBC 数据库连接工具类（实验二）。
 * 职责：加载 MySQL 驱动、获取连接、统一关闭资源。
 * 说明：实验二先提供基础工具类；实验三将在此基础上抽取公共工具类、统一异常处理与配置外置。
 */
public class DBUtil {

    /** MySQL 5.1.x 驱动类名（兼容本机 MySQL 5.6） */
    private static final String DRIVER = "com.mysql.jdbc.Driver";

    /** 数据库连接地址：score_db 为实验二新建库，useUnicode/characterEncoding 保证中文不乱码 */
    private static final String URL =
            "jdbc:mysql://localhost:3306/score_db?useUnicode=true&characterEncoding=utf8&useSSL=false";

    private static final String USER = "root";
    private static final String PASSWORD = "123456";

    static {
        try {
            // 加载 JDBC 驱动（实验二典型问题①：驱动类名写错或缺少驱动 jar 会抛 ClassNotFoundException）
            Class.forName(DRIVER);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException("MySQL JDBC 驱动加载失败，请检查 mysql-connector-java 依赖与驱动类名", e);
        }
    }

    /** 获取一个新的数据库连接 */
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    /**
     * 按 ResultSet -> Statement -> Connection 的顺序关闭资源，避免连接泄漏。
     * 实验二 DAO 主要使用 try-with-resources 自动关闭，本方法作为传统 try-finally 写法的补充。
     */
    public static void close(ResultSet rs, Statement stmt, Connection conn) {
        if (rs != null) {
            try {
                rs.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        if (stmt != null) {
            try {
                stmt.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
        if (conn != null) {
            try {
                conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}
