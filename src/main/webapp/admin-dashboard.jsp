<%@ include file="header.jsp" %>
<link rel="stylesheet" href="css/style.css">

<%
    String adminUser = (String) session.getAttribute("adminUser");
    if (adminUser == null) {
        response.sendRedirect("admin-login.jsp");
        return;
    }
%>

<div class="dashboard-container">

    <h2 class="dashboard-title">Admin Dashboard</h2>
    <p class="welcome-text">Welcome, <b><%= adminUser %></b> 👋</p>

    <div class="dashboard-buttons">

        <!-- View Leave Requests -->
        <a href="AdminLeaveListServlet">   <!-- ✔ Correct Servlet URL -->
            <div class="dash-card card-blue">
                <h3>📝 View Leave Requests</h3>
                <p>Check all pending & approved leaves</p>
            </div>
        </a>

        <!-- Logout -->
        <a href="LogoutServlet">
            <div class="dash-card card-red">
                <h3>🚪 Logout</h3>
                <p>Sign out from admin account</p>
            </div>
        </a>

    </div>

</div>

<%@ include file="footer.jsp" %>
