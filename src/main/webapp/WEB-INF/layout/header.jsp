<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Layout</title>

    <style>
        body {
            margin: 0;
            font-family: Arial;
            background: #f5f5f5;
        }
        .header {
            background: #5d4fdf;
            color: white;
            padding: 18px;
            font-size: 20px;
        }
        .sidebar {
            width: 250px;
            height: 100vh;
            background: #3f38a3;
            padding: 20px;
            position: fixed;
            top: 0;
            left: 0;
        }
        .sidebar a {
            color: white;
            display: block;
            margin: 12px 0;
            text-decoration: none;
        }

        .content {
            margin-left: 270px;
            padding: 20px;
        }
    </style>
</head>

<body>

<div class="header">Ứng dụng JSP Assignment</div>
<a href="${pageContext.request.contextPath}/change-language?lang=vi">🇻🇳 Tiếng Việt</a>
<a href="${pageContext.request.contextPath}/change-language?lang=en">🇺🇸 English</a>
<jsp:include page="/WEB-INF/layout/sidebar.jsp"/>

<div class="content"></div>




