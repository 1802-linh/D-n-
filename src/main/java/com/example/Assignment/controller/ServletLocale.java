package com.example.Assignment.controller;

import jakarta.servlet.*;
import jakarta.servlet.http.*;
import jakarta.servlet.annotation.*;

import java.io.IOException;

@WebServlet("/change-language")
public class ServletLocale extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String lang = request.getParameter("lang");

        if (lang == null) {
            lang = "en_US";
        } else if (lang.equals("vi")) {
            lang = "vi_VN";
        } else if (lang.equals("en")) {
            lang = "en_US";
        }

        // Lưu locale đúng tên
        request.getSession().setAttribute("locale", lang);

        String referer = request.getHeader("referer");
        if (referer == null) {
            referer = request.getContextPath() + "/account";
        }
        response.sendRedirect(referer);
    }




    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

    }
}
