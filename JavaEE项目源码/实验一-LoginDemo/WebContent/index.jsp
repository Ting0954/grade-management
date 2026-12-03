<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ page import="javax.servlet.http.HttpSession" %>
<%
    // 登录校验：未登录则重定向到登录页
    HttpSession session = request.getSession(false);
    String loginUser = (session != null) ? (String) session.getAttribute("loginUser") : null;
    if (loginUser == null) {
        response.sendRedirect(request.getContextPath() + "/login.jsp");
        return;
    }
%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>首页</title>
    <style>
        body {
            font-family: "Microsoft YaHei", sans-serif;
            background: #f0f2f5;
            margin: 0;
        }
        .header {
            background: #1890ff;
            color: #fff;
            padding: 15px 30px;
            display: flex;
            justify-content: space-between;
            align-items: center;
        }
        .header h1 {
            margin: 0;
            font-size: 20px;
        }
        .header .user-info {
            font-size: 14px;
        }
        .header .logout-btn {
            color: #fff;
            text-decoration: none;
            margin-left: 15px;
            border: 1px solid #fff;
            padding: 4px 12px;
            border-radius: 4px;
        }
        .header .logout-btn:hover {
            background: rgba(255,255,255,0.2);
        }
        .content {
            max-width: 800px;
            margin: 60px auto;
            background: #fff;
            padding: 40px;
            border-radius: 8px;
            box-shadow: 0 2px 12px rgba(0,0,0,0.1);
        }
        .content h2 {
            color: #333;
        }
        .content p {
            color: #666;
            line-height: 1.8;
        }
        .welcome {
            font-size: 18px;
            color: #1890ff;
            margin-bottom: 20px;
        }
    </style>
</head>
<body>
    <div class="header">
        <h1>Java Web 登录演示系统</h1>
        <div class="user-info">
            欢迎你，<span style="font-weight:bold;"><%= loginUser %></span>
            <a class="logout-btn" href="${pageContext.request.contextPath}/logout">退出登录</a>
        </div>
    </div>

    <div class="content">
        <div class="welcome">🎉 登录成功！</div>
        <h2>首页</h2>
        <p>这是登录成功后跳转的首页。用户信息保存在 Session 中，未登录直接访问此页面会被拦截并跳转到登录页。</p>
        <p>当前登录用户：<%= loginUser %></p>
        <p>Session ID：<%= session.getId() %></p>
    </div>
</body>
</html>
