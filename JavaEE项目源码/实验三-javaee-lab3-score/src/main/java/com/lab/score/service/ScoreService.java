package com.lab.score.service;

import com.lab.score.dao.ScoreDao;
import com.lab.score.entity.Score;
import com.lab.score.exception.BusinessException;

import java.math.BigDecimal;
import java.util.List;

/**
 * 成绩 Service 层（实验三分层重构后）：承载业务校验，调用 DAO 完成数据访问。
 * 校验失败统一抛 BusinessException，由 Servlet 捕获并回显；Controller 不直接写 JDBC。
 */
public class ScoreService {

    private final ScoreDao scoreDao = new ScoreDao();

    /** 查询成绩列表 */
    public List<Score> listAll() {
        return scoreDao.findAll();
    }

    /**
     * 新增成绩前的业务校验：
     * 1. 学生姓名不能为空；
     * 2. 课程名称不能为空；
     * 3. 成绩不能为空且必须在 0~100 之间。
     * 校验不通过抛出 BusinessException，由 Servlet 捕获并回显到表单页。
     */
    public void add(Score score) {
        if (score.getStudentName() == null || score.getStudentName().trim().isEmpty()) {
            throw new BusinessException("学生姓名不能为空");
        }
        if (score.getCourseName() == null || score.getCourseName().trim().isEmpty()) {
            throw new BusinessException("课程名称不能为空");
        }
        BigDecimal value = score.getScore();
        if (value == null) {
            throw new BusinessException("成绩不能为空");
        }
        if (value.compareTo(BigDecimal.ZERO) < 0
                || value.compareTo(new BigDecimal("100")) > 0) {
            throw new BusinessException("成绩必须在 0 到 100 之间");
        }
        scoreDao.insert(score);
    }
}
