<!DOCTYPE html>
<html>
<head>
    <title>Employee Leave Management System</title>
    <link rel="stylesheet" href="css/style.css">
    
    <style>
        .home-container {
            text-align: center;
            margin-top: 80px;
        }

        .btn-home {
            padding: 15px 40px;
            font-size: 20px;
            border-radius: 10px;
            margin: 20px;
            cursor: pointer;
            color: white;
            border: none;
        }

        /* Admin Button – Green */
        .admin-btn {
            background-color: #22c55e;
        }

        /* Employee Button – Pink Gradient */
        .emp-btn {
            background: linear-gradient(to right, #ec4899, #db2777);
        }
    </style>
</head>

<body>
<header style="background:#007bff; padding:15px; text-align:center; color:white;">
    <h1>Employee Leave Management System</h1>
</header>

<div class="home-container">

    <h2>Welcome</h2>
    <p>Please choose login type:</p>

    <a href="admin-login.jsp">
        <button class="btn-home admin-btn">Admin Login</button>
    </a>

    <a href="employee-login.jsp">
        <button class="btn-home emp-btn">Employee Login</button>
    </a>

</div>

</body>
</html>
