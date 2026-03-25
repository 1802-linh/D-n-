package com.example.Assignment.controller;

import com.example.Assignment.entity.Chat;
import com.example.Assignment.entity.MonHoc;
import com.example.Assignment.repository.AccountRepository;
import com.example.Assignment.repository.ChatRepository;
import com.example.Assignment.repository.MonHocRepository;
import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import org.eclipse.tags.shaded.org.apache.xml.utils.StringToStringTable;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;

@WebServlet(name = "ServletChat", value = "/ServletChat")
public class ServletChat extends HttpServlet {
    private ChatRepository repo = new ChatRepository();
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String maMon = request.getParameter("maMon");
        if(maMon == null) maMon = "";

        List<Chat> chats = repo.getMessagesByMon(maMon);

        // Lấy danh sách môn học
        MonHocRepository monRepo = new MonHocRepository();
        ArrayList<MonHoc> listMonHoc = monRepo.getAll();
        request.setAttribute("listMonHoc", listMonHoc); // gửi sang JSP

        // Nếu là AJAX, chỉ trả chatBox
        String ajax = request.getHeader("X-Requested-With");
        if("XMLHttpRequest".equals(ajax)){
            response.setContentType("text/html;charset=UTF-8");
            PrintWriter out = response.getWriter();
            out.println("<div id=\"chatBox\">");
            for(Chat c : chats){
                out.printf("<p><b>%s:</b> %s</p>%n", c.getUserName(), c.getMessage());
            }
            out.println("</div>");
        } else {
            request.setAttribute("chats", chats);
            request.getRequestDispatcher("/WEB-INF/views/Chat.jsp").forward(request, response);
        }
    }


    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String maMon = request.getParameter("maMon");
        String userName = request.getParameter("userName");
        String message = request.getParameter("message");

        repo.insert(new Chat(0, maMon, userName, message, null));

        // Trả về status 200 cho AJAX
        response.setStatus(HttpServletResponse.SC_OK);
    }
    }

