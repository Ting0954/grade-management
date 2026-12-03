package com.lab.score.filter;

import com.lab.score.entity.User;

import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.FilterConfig;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import java.io.IOException;

/**
 * 登录检查过滤器（实验三）。
 * 拦截 /*，但放行登录、注销、登录页、首页与静态资源；
 * 其余受保护路径（/score、/score/add 等）必须在 HttpSession 中存在 loginUser，
 * 否则重定向到 /login 登录页。
 * 在 web.xml 中其 filter-mapping 声明在 EncodingFilter 之后，形成“先统一编码、再登录鉴权”的链顺序。
 */
public class LoginFilter implements Filter {

    @Override
    public void init(FilterConfig filterConfig) {
        // 无需初始化参数
    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse resp = (HttpServletResponse) response;

        String contextPath = req.getContextPath();
        // 去掉上下文路径后的相对路径，例如 /score、/login
        String path = req.getRequestURI().substring(contextPath.length());

        // 放行规则：登录/注销、登录页、首页、根路径、静态资源
        if ("/login".equals(path)
                || "/logout".equals(path)
                || "/login.jsp".equals(path)
                || "/index.jsp".equals(path)
                || "/".equals(path)
                || path.startsWith("/static/")) {
            chain.doFilter(req, resp);
            return;
        }

        // 受保护资源：检查 Session 中的登录用户（不创建新 Session）
        HttpSession session = req.getSession(false);
        User loginUser = (session == null) ? null : (User) session.getAttribute("loginUser");
        if (loginUser == null) {
            // 未登录：重定向到登录页
            resp.sendRedirect(contextPath + "/login");
            return;
        }

        // 已登录：放行
        chain.doFilter(req, resp);
    }

    @Override
    public void destroy() {
        // 无需释放资源
    }
}
