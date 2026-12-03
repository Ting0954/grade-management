package com.lab.score.dao;

import com.lab.score.entity.Score;
import com.lab.score.util.DBUtil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 * 成绩 DAO 层：使用 JDBC PreparedStatement 完成列表查询与新增。
 * 资源关闭：使用 try-with-resources，Connection / PreparedStatement / ResultSet
 * 会在代码块结束时按逆序自动关闭，避免连接泄漏。
 */
public class ScoreDao {

    /**
     * 查询全部成绩，按 id 倒序（最新新增的记录排在最前，便于页面验证）。
     * create_time 用 DATE_FORMAT 格式化为字符串，方便 JSP 直接展示。
     */
    public List<Score> findAll() {
        String sql = "SELECT id, student_name, course_name, score, "
                + "DATE_FORMAT(create_time, '%Y-%m-%d %H:%i:%s') AS create_time "
                + "FROM score ORDER BY id DESC";

        List<Score> list = new ArrayList<Score>();

        // try-with-resources：括号内声明的资源在块结束后自动 close
        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Score s = new Score();
                s.setId(rs.getLong("id"));
                s.setStudentName(rs.getString("student_name"));
                s.setCourseName(rs.getString("course_name"));
                s.setScore(rs.getBigDecimal("score"));
                s.setCreateTime(rs.getString("create_time"));
                list.add(s);
            }
        } catch (SQLException e) {
            // 真实项目中会记录日志并向上抛出统一异常；实验二先包装为运行时异常
            throw new RuntimeException("查询成绩列表失败：" + e.getMessage(), e);
        }
        return list;
    }

    /**
     * 新增一条成绩。使用占位符 ? 预编译，避免 SQL 拼接与注入风险。
     *
     * @return 受影响行数，正常为 1
     */
    public int insert(Score score) {
        String sql = "INSERT INTO score(student_name, course_name, score) VALUES (?, ?, ?)";

        try (Connection conn = DBUtil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, score.getStudentName());
            ps.setString(2, score.getCourseName());
            ps.setBigDecimal(3, score.getScore());
            return ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException("新增成绩失败：" + e.getMessage(), e);
        }
    }
}
