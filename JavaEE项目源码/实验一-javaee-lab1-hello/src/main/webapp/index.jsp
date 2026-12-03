<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <title>实验一 首页</title>
    <style>
        body { font-family: 'Microsoft YaHei', sans-serif; max-width: 760px; margin: 40px auto; line-height: 1.8; }
        .card { border: 1px solid #d9d9d9; border-radius: 8px; padding: 24px 32px; background: #fafafa; }
        h2 { color: #1f4e79; }
        input[type=text] { padding: 6px 10px; width: 200px; }
        button { padding: 6px 18px; background: #1f6feb; color: #fff; border: none; border-radius: 4px; cursor: pointer; }
        a { color: #1f6feb; }
    </style>
</head>
<body>
<div class="card">
    <h2>JavaEE8 实验一：Servlet 基础</h2>
    <p>本项目使用 JavaEE8（<code>javax.*</code>）+ Tomcat9，未使用 JakartaEE（<code>jakarta.*</code>）。</p>

    <form action="hello" method="get">
        <label>你的名字：
            <input type="text" name="name" value="母函嫣">
        </label>
        <button type="submit">访问 /hello</button>
    </form>

    <p>或直接访问：
        <a href="hello">hello（不带参数）</a> ｜
        <a href="hello?name=母函嫣">hello?name=母函嫣</a>
    </p>
</div>
</body>
</html>
