package com.ems.web;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import com.ems.dao.AdminDao;
import com.ems.model.Admin;

@WebServlet("/AdminLoginServlet")
public class AdminLoginServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String username = req.getParameter("username");
        String password = req.getParameter("password");

        Admin admin = AdminDao.login(username, password);

        if (admin != null) {
            HttpSession session = req.getSession();
            session.setAttribute("adminUser", admin.getUsername());
            resp.sendRedirect("admin-dashboard.jsp");
        } else {
            resp.sendRedirect("admin-login.jsp?error=1");
        }
    }
}
