package com.lab.score.entity;

import java.math.BigDecimal;

/**
 * 学生成绩实体，对应数据库表 score。
 * 字段：主键 id、学生姓名、课程名称、成绩、创建时间。
 */
public class Score {

    private Long id;
    private String studentName;
    private String courseName;
    private BigDecimal score;
    private String createTime;

    public Score() {
    }

    public Score(Long id, String studentName, String courseName, BigDecimal score, String createTime) {
        this.id = id;
        this.studentName = studentName;
        this.courseName = courseName;
        this.score = score;
        this.createTime = createTime;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getStudentName() {
        return studentName;
    }

    public void setStudentName(String studentName) {
        this.studentName = studentName;
    }

    public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }

    public BigDecimal getScore() {
        return score;
    }

    public void setScore(BigDecimal score) {
        this.score = score;
    }

    public String getCreateTime() {
        return createTime;
    }

    public void setCreateTime(String createTime) {
        this.createTime = createTime;
    }
}
