package com.ems.web;

import java.io.IOException;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import com.ems.dao.EmployeeDao;
import com.ems.model.Employee;

@WebServlet("/EmployeeLoginServlet")
public class EmployeeLoginServlet extends HttpServlet {

    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        String username = req.getParameter("email");   // textbox name = email
        String password = req.getParameter("password");

        Employee emp = EmployeeDao.login(username, password);

        if (emp != null) {
            HttpSession session = req.getSession();
            session.setAttribute("employee", emp);
            resp.sendRedirect("employee-dashboard.jsp");
        } else {
            resp.sendRedirect("employee-login.jsp?error=1");
        }
    }
}
