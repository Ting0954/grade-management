<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="zh-CN">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>新增成绩 - 实验三</title>
    <style>
        * { box-sizing: border-box; }
        body { margin: 0; font-family: "Microsoft YaHei", "PingFang SC", Arial, sans-serif;
               background: #f2f5fa; color: #2c3e50; }
        .container { max-width: 560px; margin: 40px auto; background: #fff; padding: 28px 36px;
                     border-radius: 12px; box-shadow: 0 6px 24px rgba(40, 80, 140, .10); }
        .topbar { display: flex; justify-content: space-between; align-items: center; margin-bottom: 18px; }
        h2 { margin: 0; color: #1f4e79; font-size: 21px; }
        .userbox { font-size: 13px; color: #5a6b7f; display: flex; align-items: center; gap: 10px; }
        .btn-logout { color: #c0392b; text-decoration: none; border: 1px solid #e6b3ad;
                      padding: 4px 12px; border-radius: 6px; font-size: 12.5px; background: #fdf3f2; }
        label { display: block; margin: 14px 0 6px; font-size: 14px; color: #34495e; font-weight: 600; }
        input { width: 100%; padding: 10px 12px; border: 1px solid #cfd8e3; border-radius: 7px;
                font-size: 14px; outline: none; }
        input:focus { border-color: #2f7ed8; box-shadow: 0 0 0 3px rgba(47, 126, 216, .15); }
        .err { background: #fdecea; color: #c0392b; border: 1px solid #f5c6c2; padding: 10px 14px;
               border-radius: 7px; margin-bottom: 14px; font-size: 14px; }
        .actions { margin-top: 22px; display: flex; gap: 12px; }
        .btn { display: inline-block; padding: 10px 22px; background: #2f7ed8; color: #fff;
               text-decoration: none; border-radius: 7px; font-size: 14px; border: none; cursor: pointer; }
        .btn:hover { background: #1f66b8; }
        .ghost { background: #eef2f7; color: #445; }
        .ghost:hover { background: #e2e8f0; }
        .tip { margin-top: 16px; color: #8a94a6; font-size: 12.5px; line-height: 1.7; }
    </style>
</head>
<body>
<div class="container">
    <div class="topbar">
        <h2>新增学生成绩</h2>
        <div class="userbox">
            <span>欢迎，<b><c:out value="${loginUser.realName}"/></b></span>
            <a class="btn-logout" href="${pageContext.request.contextPath}/logout">注销</a>
        </div>
    </div>

    <c:if test="${not empty error}">
        <div class="err">提交失败：<c:out value="${error}"/></div>
    </c:if>

    <form method="post" action="${pageContext.request.contextPath}/score/add">
        <label for="studentName">学生姓名</label>
        <input id="studentName" type="text" name="studentName"
               value="<c:out value='${form.studentName}'/>" placeholder="例如：母函嫣">

        <label for="courseName">课程名称</label>
        <input id="courseName" type="text" name="courseName"
               value="<c:out value='${form.courseName}'/>" placeholder="例如：Java EE企业级开发">

        <label for="score">成绩（0 ~ 100）</label>
        <input id="score" type="number" name="score" step="0.01" min="0" max="100"
               value="<c:out value='${form.score}'/>" placeholder="例如：95.5">

        <div class="actions">
            <button type="submit" class="btn">保存</button>
            <a class="btn ghost" href="${pageContext.request.contextPath}/score">返回列表</a>
        </div>
    </form>

    <p class="tip">提交后由 ScoreAddServlet 调用 ScoreService 校验，通过 ScoreDao 写入 MySQL；成功后重定向回列表页。表单错误回显与已填内容回填均使用 JSTL/EL。</p>
</div>
</body>
</html>
