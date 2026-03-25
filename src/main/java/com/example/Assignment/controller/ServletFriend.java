package com.example.Assignment.controller;

import com.example.Assignment.entity.Friend;
import com.example.Assignment.repository.FriendRepository;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/friends")
public class ServletFriend extends HttpServlet {

    private FriendRepository repo = new FriendRepository();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String editId = req.getParameter("edit");
        String deleteId = req.getParameter("delete");
        String search = req.getParameter("search");

        // DELETE
        if (deleteId != null) {
            repo.delete(Integer.parseInt(deleteId));
            resp.sendRedirect("/friends");
            return;
        }

        // EDIT
        if (editId != null) {
            Friend f = repo.getById(Integer.parseInt(editId));
            req.setAttribute("form", f);
        }

        // SEARCH / LOAD LIST
        List<Friend> ds;
        if (search != null && !search.trim().isEmpty()) {
            ds = repo.search(search.trim());
            req.setAttribute("search", search);
        } else {
            ds = repo.getAll();
        }

        req.setAttribute("ds", ds);

        // FORWARD 1 LẦN DUY NHẤT
        req.getRequestDispatcher("/WEB-INF/views/BanBe.jsp")
                .forward(req, resp);
    }


    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        req.setCharacterEncoding("UTF-8");

        String idStr = req.getParameter("id");
        String name = req.getParameter("name");
        String mssv = req.getParameter("mssv");
        String status = req.getParameter("status");

        // NEW Friend object
        Friend f = new Friend();
        f.setName(name);
        f.setMssv(mssv);
        f.setStatus(status);

        // UPDATE
        if (idStr != null && !idStr.isEmpty()) {
            f.setId(Integer.parseInt(idStr));
            repo.update(f);
        }
        // INSERT
        else {
            repo.insert(f);
        }

        resp.sendRedirect("/friends");
    }
}
