<%@ page import="java.util.List" %>
<%@ page import="com.ems.model.LeaveRequest" %>
<%@ include file="header.jsp" %>

<link rel="stylesheet" href="css/style.css">

<%
    String adminUser = (String) session.getAttribute("adminUser");
    if (adminUser == null) {
        response.sendRedirect("admin-login.jsp");
        return;
    }

    List<LeaveRequest> leaves = (List<LeaveRequest>) request.getAttribute("leaves");
%>

<div class="page-container">

<h2 class="title">All Leave Requests</h2>

<table class="table">
    <tr class="table-header">
        <th>ID</th>
        <th>Employee Name</th>
        <th>Leave Type</th>
        <th>From</th>
        <th>To</th>
        <th>Reason</th>
        <th>Status</th>
        <th>Action</th>
    </tr>

    <%
        if (leaves != null) {
            for (LeaveRequest lr : leaves) {
    %>

    <tr>
        <td><%= lr.getId() %></td>
        <td><%= lr.getEmployeeName() %></td>
        <td><%= lr.getLeaveType() %></td>
        <td><%= lr.getFromDate() %></td>
        <td><%= lr.getToDate() %></td>
        <td><%= lr.getReason() %></td>
        <td><%= lr.getStatus() %></td>
        <td>
            <a href="update-leave-status?id=<%= lr.getId() %>&status=Approved">
    <button class="btn approve">Approve</button>
</a>

<a href="update-leave-status?id=<%= lr.getId() %>&status=Rejected">
    <button class="btn reject">Reject</button>
</a>
            
            
        </td>
    </tr>

    <%
            }
        }
    %>

</table>

<br>

<a href="admin-dashboard.jsp">
    <button class="btn back">Back</button>
</a>

</div>

<%@ include file="footer.jsp" %>
