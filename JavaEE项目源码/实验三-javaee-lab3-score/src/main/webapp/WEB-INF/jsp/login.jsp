<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>登录 - 学生成绩查询（实验三）</title>
    <style>
        * { box-sizing: border-box; }
        body { margin: 0; font-family: "Microsoft YaHei", "PingFang SC", Arial, sans-serif;
               background: linear-gradient(135deg, #eaf1fb, #f2f5fa); min-height: 100vh;
               display: flex; align-items: center; justify-content: center; }
        .login-card { width: 380px; background: #fff; padding: 34px 34px 28px; border-radius: 14px;
                      box-shadow: 0 10px 30px rgba(40, 80, 140, .16); }
        .login-card h2 { margin: 0 0 6px; color: #1f4e79; font-size: 21px; text-align: center; }
        .sub { text-align: center; color: #8a94a6; font-size: 12.5px; margin: 0 0 20px; }
        label { display: block; margin: 14px 0 6px; font-size: 14px; color: #34495e; font-weight: 600; }
        input { width: 100%; padding: 10px 12px; border: 1px solid #cfd8e3; border-radius: 7px;
                font-size: 14px; outline: none; }
        input:focus { border-color: #2f7ed8; box-shadow: 0 0 0 3px rgba(47, 126, 216, .15); }
        .btn { width: 100%; margin-top: 22px; padding: 11px; background: #2f7ed8; color: #fff;
               border: none; border-radius: 7px; font-size: 15px; cursor: pointer; }
        .btn:hover { background: #1f66b8; }
        .err { background: #fdecea; color: #c0392b; border: 1px solid #f5c6c2; padding: 10px 14px;
               border-radius: 7px; margin-bottom: 6px; font-size: 13.5px; }
        .tip { text-align: center; color: #9aa5b4; font-size: 12.5px; margin: 16px 0 0; }
    </style>
</head>
<body>
<div class="login-card">
    <h2>学生成绩查询系统</h2>
    <p class="sub">实验三 · HttpSession 会话 / Filter 过滤器 / JSTL</p>

    <c:if test="${not empty error}">
        <div class="err"><c:out value="${error}"/></div>
    </c:if>

    <form method="post" action="${pageContext.request.contextPath}/login">
        <label for="username">用户名</label>
        <input id="username" type="text" name="username" value="<c:out value='${username}'/>"
               placeholder="演示账号 admin" autofocus>

        <label for="password">密码</label>
        <input id="password" type="password" name="password" placeholder="演示密码 123456">

        <button type="submit" class="btn">登 录</button>
    </form>

    <p class="tip">演示账号：admin　密码：123456</p>
</div>
</body>
</html>
