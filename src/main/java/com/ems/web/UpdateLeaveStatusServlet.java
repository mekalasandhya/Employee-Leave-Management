package com.ems.web;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import com.ems.dao.LeaveDao;

@WebServlet("/update-leave-status")
public class UpdateLeaveStatusServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);

        if (session == null || session.getAttribute("adminUser") == null) {
            resp.sendRedirect("admin-login.jsp");
            return;
        }

        int id = Integer.parseInt(req.getParameter("id"));
        String status = req.getParameter("status");

        LeaveDao.updateStatus(id, status);

        resp.sendRedirect("AdminLeaveListServlet");
    }
}
