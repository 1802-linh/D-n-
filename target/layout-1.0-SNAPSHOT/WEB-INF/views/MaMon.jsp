<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<html>
<head>
    <title>Môn học</title>
</head>
<%@ include file="/WEB-INF/layout/header.jsp" %>
<body>

<div style="margin-left:250px; padding:20px;">


    <h2>Thông Tin Môn Học</h2>

    <!-- Nút quay lại danh sách -->
    <a href="/monhoc"
       style="padding:10px;background:#5d4fdf;color:white;border-radius:8px;text-decoration:none;">
        Quản lý danh sách môn học
    </a>
    <br>
    <br>
    <form method="get" action="/monhoc" style="margin-bottom:20px;">
        <input type="text" name="q" placeholder="Tìm kiếm "
               value="${keyword != null ? keyword : ''}" />
        <button type="submit">Tìm kiếm</button>
    </form>


    <!-- Thông tin môn học -->
    <c:if test="${form != null}">
        <div id="infoBox" class="card" style="background:white;padding:20px;border-radius:12px;margin-top:20px;">
            <p><b>Mã môn:</b> ${form.maMon}</p>
            <p><b>Tên môn:</b> ${form.tenMon}</p>
            <p><b>Phòng chat:</b> ${form.phongChat}</p>

            <button onclick="document.getElementById('infoBox').style.display='none'; document.getElementById('editForm').style.display='block';"
                    style="padding:10px 14px;background:#5d4fdf;color:white;border:none;border-radius:8px;">
                Chỉnh sửa
            </button>
        </div>

        <!-- Form chỉnh sửa -->
        <div id="editForm" style="display:none;background:white;padding:20px;border-radius:12px;margin-top:20px;">
            <form method="post" action="/monhoc">
                <input type="hidden" name="id" value="${form.id}" />

                <label>Mã môn</label><br>
                <input name="maMon" value="${form.maMon}" required><br><br>

                <label>Tên môn</label><br>
                <input name="tenMon" value="${form.tenMon}" required><br><br>

                <label>Phòng chat</label><br>
                <input name="phongChat" value="${form.phongChat}" required><br><br>

                <button type="submit"
                        style="padding:10px 14px;background:green;color:white;border:none;border-radius:8px;">
                    Lưu lại
                </button>
            </form>
        </div>
    </c:if>

    <h2>Thêm Môn Học Mới</h2>
    <div style="background:white;padding:20px;border-radius:12px;margin-bottom:20px;">
        <form method="post" action="/monhoc">
            <input type="hidden" name="id" value="" /> <!-- rỗng = thêm mới -->

            <label>Mã môn</label><br>
            <input type="text" name="maMon" required><br><br>

            <label>Tên môn</label><br>
            <input type="text" name="tenMon" required><br><br>

            <label>Phòng chat</label><br>
            <input type="text" name="phongChat" required><br><br>

            <button type="submit"
                    style="padding:10px 14px;background:green;color:white;border:none;border-radius:8px;">
                Thêm mới
            </button>
        </form>
    </div>

    <!-- Form chỉnh sửa nếu bấm Sửa -->
    <c:if test="${form != null}">
        <h2>Chỉnh sửa Môn Học</h2>
        <div style="background:white;padding:20px;border-radius:12px;margin-bottom:20px;">
            <form method="post" action="/monhoc">
                <input type="hidden" name="id" value="${form.id}" />

                <label>Mã môn</label><br>
                <input name="maMon" value="${form.maMon}" required><br><br>

                <label>Tên môn</label><br>
                <input name="tenMon" value="${form.tenMon}" required><br><br>

                <label>Phòng chat</label><br>
                <input name="phongChat" value="${form.phongChat}" required><br><br>

                <button type="submit"
                        style="padding:10px 14px;background:#5d4fdf;color:white;border:none;border-radius:8px;">
                    Lưu lại
                </button>
            </form>
        </div>
    </c:if>

    <!-- Danh sách tất cả môn học -->
    <h2>Danh sách Môn Học</h2>
    <c:if test="${not empty listMonHoc}">
        <c:forEach var="m" items="${listMonHoc}">
            <div class="card" style="background:white;padding:15px;margin-top:10px;border-radius:10px;">
                <p><b>Mã môn:</b> ${m.maMon}</p>
                <p><b>Tên môn:</b> ${m.tenMon}</p>
                <p><b>Phòng chat:</b> ${m.phongChat}</p>
                <a href="/monhoc/edit?id=${m.id}">Sửa</a> |
                <a href="/monhoc/delete?id=${m.id}" onclick="return confirm('Xóa môn này?');">Xóa</a>
            </div>
        </c:forEach>
    </c:if>
    <c:if test="${empty listMonHoc}">
        <p>Chưa có môn học nào.</p>
    </c:if>

    </table>

</div>
<%@ include file="/WEB-INF/layout/footer.jsp" %>

</body>
</html>

