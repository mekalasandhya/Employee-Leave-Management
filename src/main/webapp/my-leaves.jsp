<%@ include file="header.jsp" %>
<%@ page import="java.util.List" %>
<%@ page import="com.ems.model.LeaveRequest" %>
<%@ page import="com.ems.model.Employee" %>

<link rel="stylesheet" href="css/style.css">

<%
    Employee emp = (Employee) session.getAttribute("employee");
    if (emp == null) {
        response.sendRedirect("employee-login.jsp");
        return;
    }

    List<LeaveRequest> leaves = (List<LeaveRequest>) request.getAttribute("leaves");
%>

<div class="table-container">
    <h2 class="table-title">My Leave Requests</h2>

    <table class="styled-table">

        <thead>
            <tr>
                <th>ID</th>
                <th>Leave Type</th>
                <th>From</th>
                <th>To</th>
                <th>Reason</th>
                <th>Status</th>
            </tr>
        </thead>

        <tbody>
        <%  
            if (leaves != null) {
                for (LeaveRequest lr : leaves) {
        %>
            <tr>
                <td><%= lr.getId() %></td>
                <td><%= lr.getLeaveType() %></td>
                <td><%= lr.getFromDate() %></td>
                <td><%= lr.getToDate() %></td>
                <td><%= lr.getReason() %></td>
                <td>
                    <!-- Correct and safe status class -->
                    <span class="status <%= lr.getStatus().toLowerCase().trim() %>">
                        <%= lr.getStatus() %>
                    </span>
                </td>
            </tr>
        <% 
                }
            }
        %>
        </tbody>

    </table>

    <br>
    <a href="employee-dashboard.jsp">
        <button class="btn back">Back</button>
    </a>
</div>

<%@ include file="footer.jsp" %>
