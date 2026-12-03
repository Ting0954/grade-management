<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>学生成绩列表 - 实验三</title>
    <style>
        * { box-sizing: border-box; }
        body { margin: 0; font-family: "Microsoft YaHei", "PingFang SC", Arial, sans-serif;
               background: #f2f5fa; color: #2c3e50; }
        .container { max-width: 920px; margin: 36px auto; background: #fff; padding: 28px 34px;
                     border-radius: 12px; box-shadow: 0 6px 24px rgba(40, 80, 140, .10); }
        .topbar { display: flex; justify-content: space-between; align-items: center; margin-bottom: 16px; }
        h2 { margin: 0; color: #1f4e79; font-size: 22px; }
        .userbox { font-size: 13.5px; color: #5a6b7f; display: flex; align-items: center; gap: 12px; }
        .btn-logout { color: #c0392b; text-decoration: none; border: 1px solid #e6b3ad;
                      padding: 5px 14px; border-radius: 6px; font-size: 13px; background: #fdf3f2; }
        .btn-logout:hover { background: #fbe5e2; }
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
        .tip { margin-top: 14px; color: #7a8699; font-size: 13px; line-height: 1.7; }
        .empty { text-align: center; color: #99a3b2; padding: 26px 0; }
    </style>
</head>
<body>
<div class="container">
    <div class="topbar">
        <h2>学生成绩查询（JSP/Servlet MVC + JDBC）</h2>
        <div class="userbox">
            <span>欢迎，<b><c:out value="${loginUser.realName}"/></b></span>
            <a class="btn-logout" href="${pageContext.request.contextPath}/logout">注销</a>
        </div>
    </div>

    <c:if test="${param.msg == 'ok'}">
        <div class="ok">新增成功，成绩列表已刷新。</div>
    </c:if>

    <div class="toolbar">
        <span style="color:#5a6b7f;font-size:14px;">当前共 <b><c:out value="${fn:length(scoreList)}"/></b> 条成绩记录</span>
        <a class="btn" href="${pageContext.request.contextPath}/score/add">+ 新增成绩</a>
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
        <c:forEach items="${scoreList}" var="s">
            <tr>
                <td><c:out value="${s.id}"/></td>
                <td><c:out value="${s.studentName}"/></td>
                <td><c:out value="${s.courseName}"/></td>
                <td><c:out value="${s.score}"/></td>
                <td><c:out value="${s.createTime}"/></td>
            </tr>
        </c:forEach>
        <c:if test="${empty scoreList}">
            <tr><td colspan="5" class="empty">暂无数据</td></tr>
        </c:if>
        </tbody>
    </table>

    <p class="tip">说明：本页使用 JSTL/EL（c:forEach 循环、c:if 条件、c:out 输出）渲染，替代实验二的 Java 脚本片段；登录状态由 LoginFilter 与 HttpSession 共同保护，未登录访问会被重定向到登录页。</p>
</div>
</body>
</html>
