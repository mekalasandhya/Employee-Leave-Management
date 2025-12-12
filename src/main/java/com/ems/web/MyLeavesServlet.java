package com.ems.web;

import java.io.IOException;
import java.util.List;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import com.ems.dao.LeaveDao;
import com.ems.model.Employee;
import com.ems.model.LeaveRequest;

@WebServlet("/MyLeavesServlet")
public class MyLeavesServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        HttpSession session = req.getSession();
        Employee emp = (Employee) session.getAttribute("employee");

        // 🔐 User not logged in → Redirect to login
        if (emp == null) {
            resp.sendRedirect("employee-login.jsp");
            return;
        }

        // 📌 Load all leaves for logged employee
        List<LeaveRequest> leaves = LeaveDao.getLeavesByEmployee(emp.getId());

        // Send data to JSP
        req.setAttribute("leaves", leaves);

        // Forward to JSP
        req.getRequestDispatcher("my-leaves.jsp").forward(req, resp);
    }
}
