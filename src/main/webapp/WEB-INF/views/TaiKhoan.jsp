<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>

<!-- i18n -->
<fmt:setLocale value="${sessionScope.locale != null ? sessionScope.locale : 'en_US'}"/>
<fmt:setBundle basename="messages"/>

<html>
<head>
    <title><fmt:message key="title.account"/></title>

    <script>
        function showForm() {
            document.getElementById("infoBox").style.display = "none";
            document.getElementById("editForm").style.display = "block";
        }
    </script>
</head>

<%@ include file="/WEB-INF/layout/header.jsp" %>

<body>

<h2><fmt:message key="title.account"/></h2>

<div class="banner" style="background:#5d4fdf;color:white;padding:18px;border-radius:12px;">
    <fmt:message key="account.info"/>
</div>

<a href="/account?action=list"
   style="margin-top:15px;display:inline-block;padding:10px 14px;background:#5d4fdf;
          color:white;border-radius:8px;text-decoration:none;">
    <fmt:message key="account.manage"/>
</a>

<div id="infoBox" style="background:white;padding:20px;border-radius:12px;margin-top:20px;">
    <p><b><fmt:message key="account.mssv"/>:</b> ${acc.mssv}</p>
    <p><b><fmt:message key="account.name"/>:</b> ${acc.name}</p>
    <p><b><fmt:message key="account.email"/>:</b> ${acc.email}</p>

    <button onclick="showForm()">
        <fmt:message key="button.edit"/>
    </button>
</div>

<div id="editForm" style="display:none;background:white;padding:20px;border-radius:12px;margin-top:20px;">
    <form method="post" action="/account">
        <input type="hidden" name="action" value="update"/>
        <input type="hidden" name="id" value="${acc.id}"/>

        <label><fmt:message key="account.mssv"/></label><br>
        <input name="mssv" value="${acc.mssv}" required><br><br>

        <label><fmt:message key="account.name"/></label><br>
        <input name="name" value="${acc.name}" required><br><br>

        <label><fmt:message key="account.email"/></label><br>
        <input name="email" value="${acc.email}" required><br><br>

        <button type="submit">
            <fmt:message key="button.save"/>
        </button>
    </form>
</div>

<%@ include file="/WEB-INF/layout/footer.jsp" %>

</body>
</html>
