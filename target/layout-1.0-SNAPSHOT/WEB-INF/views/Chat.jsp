<%@ page contentType="text/html;charset=UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

<div style="margin-left:250px; padding:20px;">
    <h2>Chat Môn Học</h2>

    <!-- Chọn môn -->
    <label>Chọn môn học:</label>
    <select id="subjectSelect">
        <c:forEach var="m" items="${listMonHoc}">
            <option value="${m.maMon}">${m.tenMon} - ${m.phongChat}</option>
        </c:forEach>
    </select>

    <!-- Hộp chat -->
    <div id="chatBox" style="background:white;height:400px;overflow-y:auto;padding:10px;margin-top:10px;border-radius:10px;">
        <c:forEach var="c" items="${chats}">
            <p><b>${c.userName}:</b> ${c.message}</p>
        </c:forEach>
    </div>

    <!-- Form gửi tin nhắn -->
    <form id="chatForm">
        <input type="text" id="userName" placeholder="Tên bạn..." required>
        <input type="text" id="message" placeholder="Nhập tin nhắn..." required>
        <button type="submit">Gửi</button>
    </form>
</div>

<script>
    const chatBox = document.getElementById("chatBox");
    const chatForm = document.getElementById("chatForm");
    const subjectSelect = document.getElementById("subjectSelect");

    // Load tin nhắn theo môn học
    function loadMessages(maMon){
        fetch("ServletChat?maMon=" + encodeURIComponent(maMon))
            .then(response => response.text())
            .then(html => {
                // Tạo DOM ảo để lấy nội dung chatBox
                const temp = document.createElement('div');
                temp.innerHTML = html;
                const newChatBox = temp.querySelector("#chatBox");
                if(newChatBox){
                    chatBox.innerHTML = newChatBox.innerHTML;
                    chatBox.scrollTop = chatBox.scrollHeight;
                }
            });
    }

    // Khi gửi tin nhắn
    chatForm.addEventListener("submit", function(e){
        e.preventDefault();
        const userName = document.getElementById("userName").value.trim();
        const message = document.getElementById("message").value.trim();
        const maMon = subjectSelect.value;

        if(userName && message){
            fetch("ServletChat", {
                method: "POST",
                headers: {'Content-Type':'application/x-www-form-urlencoded'},
                body: "userName=" + encodeURIComponent(userName)
                    + "&message=" + encodeURIComponent(message)
                    + "&maMon=" + encodeURIComponent(maMon)
            }).then(()=> {
                document.getElementById("message").value = "";
                loadMessages(maMon);
            });
        }
    });

    // Khi chọn môn khác
    subjectSelect.addEventListener("change", function(){
        loadMessages(this.value);
    });

    // Load tin nhắn mặc định khi vào trang
    if(subjectSelect.value){
        loadMessages(subjectSelect.value);
    }
</script>
