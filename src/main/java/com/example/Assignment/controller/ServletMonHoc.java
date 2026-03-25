package com.example.Assignment.controller;

import com.example.Assignment.entity.MonHoc;
import com.example.Assignment.repository.MonHocRepository;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.ArrayList;

@WebServlet({"/monhoc", "/monhoc/edit", "/monhoc/delete"})
public class ServletMonHoc extends HttpServlet {

    MonHocRepository repo = new MonHocRepository();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String uri = request.getRequestURI();

        if (uri.contains("edit")) {
            int id = Integer.parseInt(request.getParameter("id"));
            MonHoc m = repo.findById(id);
            request.setAttribute("form", m);
        }

        if (uri.contains("delete")) {
            int id = Integer.parseInt(request.getParameter("id"));
            repo.delete(id);
            response.sendRedirect("/monhoc");
            return;
        }

        // Lấy từ khóa tìm kiếm
        String keyword = request.getParameter("q");
        ArrayList<MonHoc> listMonHoc;
        if (keyword != null && !keyword.trim().isEmpty()) {
            listMonHoc = repo.search(keyword.trim());
            request.setAttribute("keyword", keyword); // để hiển thị lại trong input
        } else {
            listMonHoc = repo.getAll();
        }

        request.setAttribute("listMonHoc", listMonHoc);
        request.setAttribute("content", "/WEB-INF/views/MaMon.jsp");
        request.getRequestDispatcher("/WEB-INF/layout/layout.jsp").forward(request, response);
    }

        @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int id = request.getParameter("id") == "" ? 0 : Integer.parseInt(request.getParameter("id"));
        String ma = request.getParameter("maMon");
        String ten = request.getParameter("tenMon");
        String phong = request.getParameter("phongChat");

        MonHoc m = new MonHoc();
        m.setId(id);
        m.setMaMon(ma);
        m.setTenMon(ten);
        m.setPhongChat(phong);

        if (id == 0) {
            repo.insert(ma,ten,phong);
        } else {
            repo.update(m);
        }

        response.sendRedirect("/monhoc");
    }
}
