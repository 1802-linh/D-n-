<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<html>
<head>
    <title>Friends</title>
</head>

<%@ include file="/WEB-INF/layout/header.jsp" %>

<body>
<div style="margin-left:250px; padding:20px;">

    <h2>Danh sách bạn bè</h2>

    <!-- FORM ADD / UPDATE -->
    <form method="post" action="/friends">

        <input type="hidden" name="id" value="${form.id}"/>

        <label>Name:</label><br>
        <input type="text" name="name" value="${form.name}" required><br><br>

        <label>MSSV:</label><br>
        <input type="text" name="mssv" value="${form.mssv}" required><br><br>

        <label>Status:</label><br>
        <select name="status">
            <option ${form.status=='Online' ? 'selected' : ''}>Online</option>
            <option ${form.status=='Offline' ? 'selected' : ''}>Offline</option>
        </select><br><br>

        <!-- BUTTON -->
        <button type="submit">
            <c:if test="${form != null}">Update</c:if>
            <c:if test="${form == null}">Add</c:if>
        </button>

        <c:if test="${form != null}">
            <a href="/friends">Hủy</a>
        </c:if>

    </form>

    <hr>
    <!-- FORM SEARCH -->
    <form method="get" action="/friends">
        <input type="text" name="search"
               placeholder="Tìm theo tên hoặc MSSV"
               value="${search}">
        <button type="submit">Tìm</button>
        <a href="/friends">Reset</a>
    </form>

    <br>

    <!-- BẢNG DANH SÁCH -->
    <table border="1" cellpadding="10">
        <thead>
        <tr>
            <th>Name</th>
            <th>MSSV</th>
            <th>Status</th>
            <th>Action</th>
        </tr>
        </thead>

        <tbody>
        <c:forEach var="f" items="${ds}">
            <tr>
                <td>${f.name}</td>
                <td>${f.mssv}</td>
                <td>${f.status}</td>
                <td>
                    <a href="/friends?edit=${f.id}">Edit</a> |
                    <a href="/friends?delete=${f.id}"
                       onclick="return confirm('Xóa bạn này?')">Delete</a>
                </td>
            </tr>
        </c:forEach>
        </tbody>
    </table>

</div>

<%@ include file="/WEB-INF/layout/footer.jsp" %>

</body>
</html>
