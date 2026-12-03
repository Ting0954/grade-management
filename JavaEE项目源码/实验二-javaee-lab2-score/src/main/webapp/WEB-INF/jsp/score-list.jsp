<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ page import="com.lab.score.entity.Score" %>
<%@ page import="java.util.List" %>
<%
    List<Score> scoreList = (List<Score>) request.getAttribute("scoreList");
    String msg = request.getParameter("msg");
    int count = scoreList == null ? 0 : scoreList.size();
%>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>学生成绩列表 - 实验二</title>
    <style>
        * { box-sizing: border-box; }
        body { margin: 0; font-family: "Microsoft YaHei", "PingFang SC", Arial, sans-serif;
               background: #f2f5fa; color: #2c3e50; }
        .container { max-width: 900px; margin: 36px auto; background: #fff; padding: 28px 34px;
                     border-radius: 12px; box-shadow: 0 6px 24px rgba(40, 80, 140, .10); }
        h2 { margin: 0 0 18px; color: #1f4e79; }
        .toolbar { display: flex; justify-content: space-between; align-items: center; margin-bottom: 14px; }
        .btn { display: inline-block; padding: 9px 18px; background: #2f7ed8; color: #fff;
               text-decoration: none; border-radius: 7px; font-size: 14px; border: none; cursor: pointer; }
        .btn:hover { background: #1f66b8; }
        .ok { background: #e8f7ee; color: #1e7e34; border: 1px solid #b7e4c7; padding: 10px 14px;
              border-radius: 7px; margin-bottom: 14px; font-size: 14px; }
        table { width: 100%; border-collapse: collapse; font-size: 14px; }
        th, td { border: 1px solid #dce3ec; padding: 10px 12px; text-align: center; }
        th { background: #eaf1fb; color: #1f4e79; font-weight: 700; }
        tbody tr:nth-child(even) { background: #f8fbff; }
        tbody tr:hover { background: #eef5ff; }
        .tip { margin-top: 14px; color: #7a8699; font-size: 13px; }
        .empty { text-align: center; color: #99a3b2; padding: 26px 0; }
    </style>
</head>
<body>
<div class="container">
    <h2>学生成绩查询（JSP/Servlet MVC + JDBC）</h2>

    <% if ("ok".equals(msg)) { %>
        <div class="ok">新增成功，成绩列表已刷新。</div>
    <% } %>

    <div class="toolbar">
        <span style="color:#5a6b7f;font-size:14px;">当前共 <b><%= count %></b> 条成绩记录</span>
        <a class="btn" href="<%= request.getContextPath() %>/score/add">+ 新增成绩</a>
    </div>

    <table>
        <thead>
        <tr>
            <th>ID</th>
            <th>学生姓名</th>
            <th>课程名称</th>
            <th>成绩</th>
            <th>创建时间</th>
        </tr>
        </thead>
        <tbody>
        <% if (scoreList != null) {
               for (Score s : scoreList) { %>
            <tr>
                <td><%= s.getId() %></td>
                <td><%= s.getStudentName() %></td>
                <td><%= s.getCourseName() %></td>
                <td><%= s.getScore() %></td>
                <td><%= s.getCreateTime() %></td>
            </tr>
        <%     }
           } else { %>
            <tr><td colspan="5" class="empty">暂无数据</td></tr>
        <% } %>
        </tbody>
    </table>

    <p class="tip">说明：本页由 ScoreListServlet 调用 ScoreService → ScoreDao 查询 MySQL 后转发渲染；实验二使用少量 JSP 脚本片段，实验三将用 JSTL/EL 改造。</p>
</div>
</body>
</html>
