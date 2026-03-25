<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<html>
<head>
    <title>Danh sách tài khoản</title>
</head>
<body>

<h2>Danh sách tài khoản</h2>

<a href="/account?action=create">Thêm mới</a>
<br><br>

<table border="1" cellpadding="10">
    <tr>
        <th>ID</th>
        <th>MSSV</th>
        <th>Họ tên</th>
        <th>Email</th>
        <th>Hành động</th>
    </tr>

    <c:forEach var="a" items="${list}">
        <tr>
            <td>${a.id}</td>
            <td>${a.mssv}</td>
            <td>${a.name}</td>
            <td>${a.email}</td>
            <td>
                <a href="/account?action=edit&id=${a.id}">Sửa</a> |
                <a href="/account?action=delete&id=${a.id}"
                   onclick="return confirm('Xóa tài khoản này?')">Xóa</a>
            </td>
        </tr>
    </c:forEach>

</table>

<br>
<a href="/account">Quay lại thông tin tài khoản</a>

</body>
</html>
