package com.lab.score.filter;

import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.FilterConfig;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * 统一编码过滤器（实验三）。
 * 拦截 /*，在请求进入 Servlet 前统一设置请求/响应编码为 UTF-8，
 * 消除实验二中每个 Servlet 重复编写 setCharacterEncoding/setContentType 的代码。
 * 在 web.xml 中该过滤器的 filter-mapping 声明在 LoginFilter 之前，保证先编码后鉴权。
 */
public class EncodingFilter implements Filter {

    @Override
    public void init(FilterConfig filterConfig) {
        // 无需初始化参数
    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        HttpServletRequest req = (HttpServletRequest) request;
        HttpServletResponse resp = (HttpServletResponse) response;

        req.setCharacterEncoding("UTF-8");
        resp.setCharacterEncoding("UTF-8");
        resp.setContentType("text/html;charset=UTF-8");

        // 放行到过滤器链下一个节点（LoginFilter 或目标 Servlet）
        chain.doFilter(req, resp);
    }

    @Override
    public void destroy() {
        // 无需释放资源
    }
}
