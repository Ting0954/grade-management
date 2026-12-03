<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>用户登录</title>
    <style>
        body {
            font-family: "Microsoft YaHei", sans-serif;
            background: #f0f2f5;
            display: flex;
            justify-content: center;
            align-items: center;
            height: 100vh;
            margin: 0;
        }
        .login-box {
            background: #fff;
            padding: 40px;
            border-radius: 8px;
            box-shadow: 0 2px 12px rgba(0,0,0,0.1);
            width: 320px;
        }
        h2 {
            text-align: center;
            color: #333;
            margin-bottom: 30px;
        }
        .form-item {
            margin-bottom: 18px;
        }
        .form-item input {
            width: 100%;
            padding: 10px;
            border: 1px solid #d9d9d9;
            border-radius: 4px;
            box-sizing: border-box;
            font-size: 14px;
        }
        .form-item input:focus {
            border-color: #1890ff;
            outline: none;
        }
        .btn-login {
            width: 100%;
            padding: 10px;
            background: #1890ff;
            color: #fff;
            border: none;
            border-radius: 4px;
            font-size: 16px;
            cursor: pointer;
        }
        .btn-login:hover {
            background: #40a9ff;
        }
        .error-msg {
            color: #ff4d4f;
            text-align: center;
            margin-bottom: 15px;
            font-size: 13px;
        }
        .tip {
            text-align: center;
            color: #999;
            font-size: 12px;
            margin-top: 15px;
        }
    </style>
</head>
<body>
    <div class="login-box">
        <h2>用户登录</h2>

        <%-- 显示错误提示 --%>
        <%
            String error = request.getParameter("error");
            if ("wrong".equals(error)) {
        %>
            <div class="error-msg">用户名或密码错误！</div>
        <%
            } else if ("empty".equals(error)) {
        %>
            <div class="error-msg">用户名和密码不能为空！</div>
        <%
            }
        %>

        <%-- 表单提交到 LoginServlet，使用 contextPath 保证路径可移植 --%>
        <form action="${pageContext.request.contextPath}/login" method="post">
            <div class="form-item">
                <input type="text" name="username" placeholder="请输入用户名" required>
            </div>
            <div class="form-item">
                <input type="password" name="password" placeholder="请输入密码" required>
            </div>
            <button type="submit" class="btn-login">登 录</button>
        </form>

        <div class="tip">测试账号：admin / 123456</div>
    </div>
</body>
</html>
