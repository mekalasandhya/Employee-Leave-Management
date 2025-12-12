package com.ems.web;

import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import com.ems.dao.LeaveDao;
import com.ems.model.Employee;

@WebServlet("/ApplyLeaveServlet")
public class ApplyLeaveServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession();
        Employee emp = (Employee) session.getAttribute("employee");

        // If user not logged in → redirect to login page
        if (emp == null) {
            resp.sendRedirect("employee-login.jsp");
            return;
        }

        // Get form values
        String type = req.getParameter("leaveType");
        String from = req.getParameter("fromDate");
        String to = req.getParameter("toDate");
        String reason = req.getParameter("reason");

        // Save to DB
        boolean ok = LeaveDao.applyLeave(emp.getId(), type, from, to, reason);

        // Redirect based on success/failure
        if (ok) {
            // Auto-open "My Leaves" page after submission
            resp.sendRedirect("MyLeavesServlet");
        } else {
            resp.sendRedirect("apply-leave.jsp?error=1");
        }
    }
}
