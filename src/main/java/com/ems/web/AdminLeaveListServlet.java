package com.ems.web;

import java.io.IOException;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import com.ems.dao.LeaveDao;
import com.ems.model.LeaveRequest;
@WebServlet("/AdminLeaveListServlet")
public class AdminLeaveListServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession(false);
        if (session == null || session.getAttribute("adminUser") == null) {
            resp.sendRedirect("admin-login.jsp");
            return;
        }

        List<LeaveRequest> leaves = LeaveDao.getAllLeaves();
        req.setAttribute("leaves", leaves);

        req.getRequestDispatcher("admin-leave-requests.jsp").forward(req, resp);
    }
}
