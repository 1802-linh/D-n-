<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<fmt:setLocale value="${sessionScope.lang}" />
<fmt:setBundle basename="i18n.messages" />

<html>
<head>
    <title>Assignment</title>
    <style>
        body {
            margin: 0;
            font-family: Arial;
            background: #f5f5f5;
        }
        .content {
            margin-left: 260px;
            padding: 20px;
        }
    </style>
</head>

<body>

<jsp:include page="/WEB-INF/layout/header.jsp"/>
<jsp:include page="/WEB-INF/layout/sidebar.jsp"/>

<!-- ĐÂY LÀ CHỖ HIỂN THỊ NỘI DUNG TRANG CON -->
<div class="content">
    <jsp:include page="${content}"/>
</div>

<jsp:include page="/WEB-INF/layout/footer.jsp"/>

</body>
</html>

