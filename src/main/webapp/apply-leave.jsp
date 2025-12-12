<%@ include file="header.jsp" %>
<%@ page import="com.ems.model.Employee" %>
<link rel="stylesheet" href="css/style.css">

<%
    // Session check
    Employee emp = (Employee) session.getAttribute("employee");
    if (emp == null) {
        response.sendRedirect("employee-login.jsp");
        return;
    }
%>

<div class="form-container">

    <h2 class="form-title">Apply for Leave</h2>

    <form action="ApplyLeaveServlet" method="post" class="leave-form">

        <label>Leave Type</label>
        <input type="text" name="leaveType" placeholder="e.g. Sick Leave" required>

        <label>From Date</label>
        <input type="date" name="fromDate" required>

        <label>To Date</label>
        <input type="date" name="toDate" required>

        <label>Reason</label>
        <input type="text" name="reason" placeholder="Write reason…" required>

        <button type="submit" class="btn approve">Submit</button>

        <% 
            if (request.getParameter("success") != null) { 
        %>
            <p class="success-message">Leave Applied Successfully!</p>
        <% 
            } 
        %>

    </form>

    <br>

    <a href="employee-dashboard.jsp">
        <button class="btn back">Back</button>
    </a>

</div>

<%@ include file="footer.jsp" %>
