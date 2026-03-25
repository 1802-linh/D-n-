package com.example.Assignment.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;


@WebServlet("/page")
public class PageController extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String page = req.getParameter("views");
        if (page == null) page = "TinNhan"; // default = danh sách

        String contentPage;

        switch (page) {
            case "BanBe":
                contentPage = "/WEB-INF/views/BanBe.jsp";
                break;
            case "MaMon":
                contentPage = "/WEB-INF/views/MaMon.jsp";
                break;
            case "TaiKhoan":
                contentPage = "/WEB-INF/views/TaiKhoan.jsp";
                break;
            case "Chat": // thêm Chat riêng
                contentPage = "/WEB-INF/views/Chat.jsp";
                break;
            default:
                contentPage = "/WEB-INF/views/TinNhan.jsp"; // danh sách
        }

        req.setAttribute("content", contentPage);
        req.getRequestDispatcher("/WEB-INF/layout/layout.jsp").forward(req, resp);
    }
}

