package com.lab.score.servlet;

import com.lab.score.entity.Score;
import com.lab.score.service.ScoreService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.math.BigDecimal;

/**
 * 新增成绩 Controller：
 * GET  /score/add 打开新增表单；
 * POST /score/add 接收表单、调用 Service 校验与新增，成功后重定向到列表（PRG 模式），
 * 校验失败则转发回表单并回显错误信息与已填内容。
 */
@WebServlet("/score/add")
public class ScoreAddServlet extends HttpServlet {

    private final ScoreService scoreService = new ScoreService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");
        request.getRequestDispatcher("/WEB-INF/jsp/score-add.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");

        String studentName = request.getParameter("studentName");
        String courseName = request.getParameter("courseName");
        String scoreStr = request.getParameter("score");

        Score score = new Score();
        score.setStudentName(studentName == null ? null : studentName.trim());
        score.setCourseName(courseName == null ? null : courseName.trim());

        // 成绩类型转换：非数字在此拦截
        if (scoreStr != null && !scoreStr.trim().isEmpty()) {
            try {
                score.setScore(new BigDecimal(scoreStr.trim()));
            } catch (NumberFormatException e) {
                request.setAttribute("error", "成绩必须是数字，例如 95.5");
                request.setAttribute("form", score);
                request.getRequestDispatcher("/WEB-INF/jsp/score-add.jsp").forward(request, response);
                return;
            }
        }

        try {
            // 业务校验（姓名/课程非空、成绩 0~100）在 Service 层完成
            scoreService.add(score);
            // 新增成功：重定向到列表，避免刷新页面导致重复提交
            response.sendRedirect(request.getContextPath() + "/score?msg=ok");
        } catch (IllegalArgumentException e) {
            // 校验失败：回显错误与已填内容，转发回表单
            request.setAttribute("error", e.getMessage());
            request.setAttribute("form", score);
            request.getRequestDispatcher("/WEB-INF/jsp/score-add.jsp").forward(request, response);
        }
    }
}
