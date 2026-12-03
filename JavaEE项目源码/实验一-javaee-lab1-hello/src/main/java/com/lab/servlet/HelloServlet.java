package com.lab.servlet;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * 实验一第一个 Servlet。
 * 技术基线：JavaEE8（javax.servlet.*）+ Tomcat9，禁止使用 jakarta.* 包名。
 * 使用 @WebServlet 注解完成映射，访问路径为 /hello。
 */
@WebServlet(name = "HelloServlet", urlPatterns = {"/hello"})
public class HelloServlet extends HttpServlet {

    private static final long serialVersionUID = 1L;

    /**
     * 生命周期方法一：Servlet 被容器创建后、首次处理请求前调用一次。
     */
    @Override
    public void init() throws ServletException {
        System.out.println("【生命周期】HelloServlet.init() 被调用：Servlet 初始化完成。");
    }

    /**
     * 生命周期方法二：每次请求都会调用 service，由它根据请求方式分发到 doGet/doPost。
     * 这里重写仅用于打印日志，最后必须调用 super.service(...) 完成正常分发。
     */
    @Override
    protected void service(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        System.out.println("【生命周期】HelloServlet.service() 被调用：请求 URI = " + request.getRequestURI());
        super.service(request, response);
    }

    /**
     * 处理 GET 请求：读取 name 参数、输出服务器当前时间与自定义信息，并设置 UTF-8 编码。
     */
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // 1. 设置请求与响应编码，避免中文乱码
        request.setCharacterEncoding("UTF-8");
        response.setContentType("text/html;charset=UTF-8");
        response.setCharacterEncoding("UTF-8");

        // 2. 获取可选请求参数 name，未传时使用默认值
        String name = request.getParameter("name");
        if (name == null || name.trim().isEmpty()) {
            name = "同学";
        }

        // 3. 服务器当前时间（局部变量，避免共享 SimpleDateFormat 的线程安全问题）
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        String now = sdf.format(new Date());

        // 4. 输出 HTML 响应
        PrintWriter out = response.getWriter();
        out.write("<!DOCTYPE html>");
        out.write("<html lang='zh-CN'><head><meta charset='UTF-8'>");
        out.write("<title>实验一 HelloServlet</title>");
        out.write("<style>");
        out.write("body{font-family:'Microsoft YaHei',sans-serif;max-width:760px;margin:40px auto;line-height:1.8;}");
        out.write(".card{border:1px solid #d9d9d9;border-radius:8px;padding:24px 32px;background:#fafafa;}");
        out.write("h2{color:#1f4e79;} .time{color:#c00;font-weight:bold;} a{color:#1f6feb;}");
        out.write("</style></head><body><div class='card'>");
        out.write("<h2>JavaEE8 Servlet 实验一：HelloServlet</h2>");
        out.write("<p>你好，<b>" + escape(name) + "</b>！欢迎使用 JavaEE8（javax.servlet）+ Tomcat9。</p>");
        out.write("<p>服务器当前时间：<span class='time'>" + now + "</span></p>");
        out.write("<p>本次请求路径：" + request.getRequestURI() + "</p>");
        out.write("<p>接收到的 name 参数：" + escape(name) + "</p>");
        out.write("<hr>");
        out.write("<p><a href='index.jsp'>返回首页</a> ｜ ");
        out.write("<a href='hello?name=母函嫣'>带 name 参数访问 /hello</a></p>");
        out.write("</div></body></html>");
        out.flush();
    }

    /**
     * 生命周期方法三：应用卸载或容器关闭、Servlet 被销毁时调用一次，用于释放资源。
     */
    @Override
    public void destroy() {
        System.out.println("【生命周期】HelloServlet.destroy() 被调用：Servlet 即将销毁，释放资源。");
    }

    /**
     * 简单 HTML 转义，防止参数中的特殊字符破坏页面结构。
     */
    private String escape(String value) {
        if (value == null) {
            return "";
        }
        return value.replace("&", "&amp;")
                .replace("<", "&lt;")
                .replace(">", "&gt;")
                .replace("\"", "&quot;");
    }
}
