<%--
  Created by IntelliJ IDEA.
  User: M710q
  Date: 11/24/2025
  Time: 10:18 AM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix = "c" uri = "http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>Title</title>
</head>
<%@ include file="/WEB-INF/layout/header.jsp" %>
<body>
<div class="banner" style="background:#5d4fdf;color:white;padding:18px;border-radius:12px;">
    Xin chào đến phòng chat sinh viên
</div>

<%
    for (int i = 1; i <= 10; i++) {
%>
<div class="card" style="background:white;padding:18px;margin:10px;border-radius:12px;">
    <h2>Phòng chat <%= i %>
    </h2>
</div>
<%
    }
%>
</body>
<%@ include file="/WEB-INF/layout/footer.jsp" %>
</html>


