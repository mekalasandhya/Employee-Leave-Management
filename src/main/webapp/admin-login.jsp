<%@ include file="header.jsp" %>

<link rel="stylesheet" href="css/style.css">

<div class="container">

    <h2 class="form-title">Admin Login</h2>

    <form action="AdminLoginServlet" method="post" class="leave-form">

        <input type="text" name="username" placeholder="Enter Admin Username" required>
        <input type="password" name="password" placeholder="Enter Password" required>

        <button type="submit" class="btn approve">Login</button>

        <% if (request.getParameter("error") != null) { %>
            <p class="error">❌ Invalid Admin Credentials</p>
        <% } %>

    </form>

</div>

<%@ include file="footer.jsp" %>
