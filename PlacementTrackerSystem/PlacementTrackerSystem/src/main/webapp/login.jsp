<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Student Login</title>

<!-- External CSS -->
<link rel="stylesheet" href="css/login.css">

<!-- External JS -->
<script src="js/login.js" defer></script>
</head>

<body>

<div class="container">
    <h2>Student Login</h2>
	
    <%-- Show error message if login fails --%>
    <%
        String error = request.getParameter("error");
        if ("invalid".equals(error)) {
    %>
        <p class="error">Invalid Email or Password</p>
    <%
        }
    %>

    <form action="login" method="post" onsubmit="return validateLogin()">

        <input type="email" name="email" id="email"
               placeholder="Email">

        <input type="password" name="password" id="password"
               placeholder="Password">

        <button type="submit">Login</button>
    </form>

    <p class="link">
        New student?
        <a href="register.jsp">Register here</a>
    </p>
</div>

</body>
</html>
