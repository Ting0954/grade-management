package com.example.servlet;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

/**
 * 登录 Servlet：接收 username 和 password 参数，校验通过后重定向到首页
 */
public class LoginServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    // 模拟合法账号（实际项目应查数据库）
    private static final String VALID_USERNAME = "admin";
    private static final String VALID_PASSWORD = "123456";

    public LoginServlet() {
        super();
    }

    /**
     * 处理 GET 请求：重定向到登录页面
     */
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // GET 请求一般是直接访问该 Servlet，重定向到登录页
        response.sendRedirect(request.getContextPath() + "/login.jsp");
    }

    /**
     * 处理 POST 请求：接收表单参数，校验后跳转
     */
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // 1. 设置请求编码，防止中文乱码
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");

        // 2. 接收表单参数
        String username = request.getParameter("username");
        String password = request.getParameter("password");

        // 3. 非空校验
        if (username == null || username.trim().isEmpty()
                || password == null || password.trim().isEmpty()) {
            response.sendRedirect(request.getContextPath() + "/login.jsp?error=empty");
            return;
        }

        // 4. 身份校验（模拟）
        if (VALID_USERNAME.equals(username.trim()) && VALID_PASSWORD.equals(password.trim())) {
            // 校验通过：将用户信息存入 Session
            HttpSession session = request.getSession();
            session.setAttribute("loginUser", username.trim());

            // 重定向到首页（使用 contextPath 保证非 ROOT 部署也能正确跳转）
            response.sendRedirect(request.getContextPath() + "/index.jsp");
        } else {
            // 校验失败：重定向回登录页并携带错误参数
            response.sendRedirect(request.getContextPath() + "/login.jsp?error=wrong");
        }
    }
}
