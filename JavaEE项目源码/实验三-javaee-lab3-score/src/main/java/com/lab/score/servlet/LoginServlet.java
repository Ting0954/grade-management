package com.lab.score.servlet;

import com.lab.score.entity.User;
import com.lab.score.service.UserService;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

/**
 * 登录 Controller（实验三会话场景）。
 * GET  /login 打开登录页；POST /login 校验账号密码，成功后把 User 写入 HttpSession 并重定向到列表。
 * /login 已在 LoginFilter 放行，未登录用户也能访问登录页。
 */
@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    private final UserService userService = new UserService();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // 已登录用户访问登录页时直接进入列表，避免重复登录
        HttpSession session = request.getSession(false);
        if (session != null && session.getAttribute("loginUser") != null) {
            response.sendRedirect(request.getContextPath() + "/score");
            return;
        }
        request.getRequestDispatcher("/WEB-INF/jsp/login.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String username = request.getParameter("username");
        String password = request.getParameter("password");

        User user = userService.login(username, password);
        if (user != null) {
            // 登录成功：写入 HttpSession（getSession(true) 不存在则新建）
            HttpSession session = request.getSession(true);
            session.setAttribute("loginUser", user);
            // PRG：重定向到列表，避免刷新重复提交登录
            response.sendRedirect(request.getContextPath() + "/score");
        } else {
            // 登录失败：回显错误与已输入用户名，转发回登录页
            request.setAttribute("error", "用户名或密码错误（演示账号 admin / 123456）");
            request.setAttribute("username", username);
            request.getRequestDispatcher("/WEB-INF/jsp/login.jsp").forward(request, response);
        }
    }
}
