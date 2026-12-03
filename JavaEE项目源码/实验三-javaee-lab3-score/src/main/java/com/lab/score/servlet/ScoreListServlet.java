package com.lab.score.servlet;

import com.lab.score.entity.Score;
import com.lab.score.service.ScoreService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.List;

/**
 * 成绩列表 Controller（实验三分层重构后）。
 * 编码统一由 EncodingFilter 处理，Servlet 不再重复设置；
 * 接收 /score 请求，调用 Service 查询，转发到列表 JSP（JSTL/EL 渲染）。
 */
@WebServlet("/score")
public class ScoreListServlet extends HttpServlet {

    private final ScoreService scoreService = new ScoreService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // 1. 调用 Service 获取列表（Servlet 不直接写 JDBC）
        List<Score> scoreList = scoreService.listAll();

        // 2. 放入 request 域，转发给 JSP 渲染
        request.setAttribute("scoreList", scoreList);
        request.getRequestDispatcher("/WEB-INF/jsp/score-list.jsp").forward(request, response);
    }
}
