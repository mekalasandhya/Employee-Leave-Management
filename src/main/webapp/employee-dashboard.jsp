<%@ include file="header.jsp" %>
<%@ page import="com.ems.model.Employee" %>
<link rel="stylesheet" href="css/style.css">

<%
    // Check if employee is logged in
    Employee emp = (Employee) session.getAttribute("employee");
    if (emp == null) {
        response.sendRedirect("employee-login.jsp");
        return;
    }
%>

<div class="dashboard-container">

    <h2 class="dashboard-title">Employee Dashboard</h2>
    <p class="welcome-text">Welcome, <b><%= emp.getName() %></b> 👋</p>

    <div class="dashboard-buttons">

        <!-- Apply Leave -->
        <a href="apply-leave.jsp">
            <div class="dash-card card-blue">
                <h3>📝 Apply Leave</h3>
                <p>Submit a new leave request</p>
            </div>
        </a>

        <!-- My Leave History -->
        <a href="MyLeavesServlet">
            <div class="dash-card card-green">
                <h3>📄 My Leaves</h3>
                <p>View your submitted leaves</p>
            </div>
        </a>

        <!-- Logout -->
        <a href="LogoutServlet">
            <div class="dash-card card-red">
                <h3>🚪 Logout</h3>
                <p>Sign out from your account</p>
            </div>
        </a>

    </div>
</div>

<%@ include file="footer.jsp" %>
