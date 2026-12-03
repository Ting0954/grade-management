<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%-- 访问上下文根 /javaee-lab2-score/ 时重定向到成绩列表 Servlet --%>
<% response.sendRedirect(request.getContextPath() + "/score"); %>
