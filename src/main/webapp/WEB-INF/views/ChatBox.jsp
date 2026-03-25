<%--
  Created by IntelliJ IDEA.
  User: HP
  Date: 12/12/2025
  Time: 2:27 PM
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <title>Title</title>
</head>
<body>
<div id="chatBox" style="background:white;height:400px;overflow-y:auto;padding:10px;margin-top:10px;border-radius:10px;">
    <c:forEach var="c" items="${chats}">
        <p><b>${c.userName}:</b> ${c.message}</p>
    </c:forEach>
</div>
</body>
</html>
