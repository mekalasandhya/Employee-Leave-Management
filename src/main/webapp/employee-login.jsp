<%@ include file="header.jsp" %>

<link rel="stylesheet" href="css/style.css">

<div class="container">
    <h2>Employee Login</h2>

    <form action="EmployeeLoginServlet" method="post">

        <input type="text" name="email" placeholder="Enter Username" required><br>
        <input type="password" name="password" placeholder="Enter Password" required><br>

        <button type="submit">Login</button>

        <% 
            if (request.getParameter("error") != null) { 
        %>
            <p class="error">Invalid Username or Password!</p>
        <% 
            } 
        %>

    </form>
</div>

<%@ include file="footer.jsp" %>
