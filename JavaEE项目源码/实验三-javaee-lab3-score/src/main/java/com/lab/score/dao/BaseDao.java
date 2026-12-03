package com.lab.score.dao;

import com.lab.score.exception.BusinessException;
import com.lab.score.util.DBUtil;

import java.sql.Connection;
import java.sql.SQLException;

/**
 * DAO 公共基类（实验三分层重构）。
 * 把各 DAO 重复的“获取连接、异常包装”等代码抽取到此处，子类只关注具体 SQL 与结果集映射，
 * 消除实验二中 ScoreDao 里重复的 DBUtil.getConnection() 与 try-catch 包装样板代码。
 */
public abstract class BaseDao {

    /** 获取数据库连接（统一委托 DBUtil） */
    protected Connection getConnection() throws SQLException {
        return DBUtil.getConnection();
    }

    /** 把底层 SQLException 统一包装为 BusinessException 向上抛 */
    protected BusinessException wrap(String action, SQLException e) {
        return new BusinessException(action + "：" + e.getMessage(), e);
    }
}
