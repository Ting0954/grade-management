<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.lab.score.entity.Score" %>
<%
    String error = (String) request.getAttribute("error");
    Score form = (Score) request.getAttribute("form");
    String studentName = (form != null && form.getStudentName() != null) ? form.getStudentName() : "";
    String courseName = (form != null && form.getCourseName() != null) ? form.getCourseName() : "";
    String scoreVal = (form != null && form.getScore() != null) ? form.getScore().toPlainString() : "";
%>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>新增成绩 - 实验二</title>
    <style>
        * { box-sizing: border-box; }
        body { margin: 0; font-family: "Microsoft YaHei", "PingFang SC", Arial, sans-serif;
               background: #f2f5fa; color: #2c3e50; }
        .container { max-width: 520px; margin: 48px auto; background: #fff; padding: 30px 36px;
                     border-radius: 12px; box-shadow: 0 6px 24px rgba(40, 80, 140, .10); }
        h2 { margin: 0 0 20px; color: #1f4e79; }
        label { display: block; margin: 14px 0 6px; font-size: 14px; color: #34495e; font-weight: 600; }
        input { width: 100%; padding: 10px 12px; border: 1px solid #cfd8e3; border-radius: 7px;
                font-size: 14px; outline: none; }
        input:focus { border-color: #2f7ed8; box-shadow: 0 0 0 3px rgba(47,126,216,.15); }
        .err { background: #fdecea; color: #c0392b; border: 1px solid #f5c6c2; padding: 10px 14px;
               border-radius: 7px; margin-bottom: 14px; font-size: 14px; }
        .actions { margin-top: 22px; display: flex; gap: 12px; }
        .btn { display: inline-block; padding: 10px 22px; background: #2f7ed8; color: #fff;
               text-decoration: none; border-radius: 7px; font-size: 14px; border: none; cursor: pointer; }
        .btn:hover { background: #1f66b8; }
        .ghost { background: #eef2f7; color: #445; }
        .ghost:hover { background: #e2e8f0; }
        .tip { margin-top: 16px; color: #8a94a6; font-size: 12.5px; }
    </style>
</head>
<body>
<div class="container">
    <h2>新增学生成绩</h2>

    <% if (error != null) { %>
        <div class="err">提交失败：<%= error %></div>
    <% } %>

    <form method="post" action="<%= request.getContextPath() %>/score/add">
        <label for="studentName">学生姓名</label>
        <input id="studentName" type="text" name="studentName" value="<%= studentName %>" placeholder="例如：母函嫣">

        <label for="courseName">课程名称</label>
        <input id="courseName" type="text" name="courseName" value="<%= courseName %>" placeholder="例如：Java EE企业级开发">

        <label for="score">成绩（0 ~ 100）</label>
        <input id="score" type="number" name="score" step="0.01" min="0" max="100" value="<%= scoreVal %>" placeholder="例如：95.5">

        <div class="actions">
            <button type="submit" class="btn">保存</button>
            <a class="btn ghost" href="<%= request.getContextPath() %>/score">返回列表</a>
        </div>
    </form>

    <p class="tip">提交后由 ScoreAddServlet 调用 ScoreService 校验，通过 ScoreDao 写入 MySQL；成功后重定向回列表页。</p>
</div>
</body>
</html>
