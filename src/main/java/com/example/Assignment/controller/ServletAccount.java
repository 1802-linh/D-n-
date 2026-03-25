package com.example.Assignment.controller;

import com.example.Assignment.entity.Account;
import com.example.Assignment.repository.AccountRepository;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;
import jakarta.servlet.http.HttpServletRequest;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

@WebServlet("/account")
public class ServletAccount extends HttpServlet {

    private AccountRepository repo = new AccountRepository();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        // ================== HIỂN THỊ THÔNG TIN TÀI KHOẢN (BÀI 2) ==================
        if (action == null) {
            Account acc = repo.getFirst();

            request.setAttribute("acc", acc);
            request.setAttribute("content", "/WEB-INF/views/TaiKhoan.jsp");
            request.getRequestDispatcher("/WEB-INF/layout/layout.jsp")
                    .forward(request, response);
            return;
        }

        // ================== CRUD BÀI 1 ==================
        switch (action) {

            case "list":
                // 🔧 FIX DUY NHẤT Ở ĐÂY
                List<Account> listAccount = repo.getAll();

                request.setAttribute("list", listAccount);
                request.getRequestDispatcher("/WEB-INF/views/list.jsp")
                        .forward(request, response);
                break;



            case "edit":
                int idEdit = Integer.parseInt(request.getParameter("id"));
                Account a = repo.getById(idEdit);

                request.setAttribute("acc", a);
                request.getRequestDispatcher("/WEB-INF/views/update.jsp")
                        .forward(request, response);
                break;

            case "delete":
                int idDelete = Integer.parseInt(request.getParameter("id"));
                repo.delete(idDelete);

                response.sendRedirect("account?action=list");
                break;

            default:
                response.sendRedirect("account");
        }
    }


    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        // ===== THÊM =====
        if ("store".equals(action)) {
            String mssv = request.getParameter("mssv");
            String name = request.getParameter("name");
            String email = request.getParameter("email");

            repo.insert(new Account(0, mssv, name, email));
            response.sendRedirect("account?action=list");
        }

        // ===== CẬP NHẬT =====
        else if ("update".equals(action)) {

            String idStr = request.getParameter("id");

            if (idStr == null || idStr.isEmpty()) {
                // Không có id → quay về danh sách, tránh crash
                response.sendRedirect("account?action=list");
                return;
            }

            int id = Integer.parseInt(idStr);
            String mssv = request.getParameter("mssv");
            String name = request.getParameter("name");
            String email = request.getParameter("email");

            repo.update(new Account(id, mssv, name, email));
            response.sendRedirect("account?action=list");
        }

    }
}
