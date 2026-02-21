<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Company Registration</title>

<link rel="stylesheet" href="css/company_register.css">
<script src="js/company_register.js" defer></script>

</head>
<body>

<div class="container">
    <h2>Company Registration</h2>

    <%
        String msg = request.getParameter("msg");
        String err = request.getParameter("err");
        if (msg != null) {
    %>
        <div class="msg"><%= msg %></div>
    <%
        }
        if (err != null) {
    %>
        <div class="error"><%= err %></div>
    <%
        }
    %>

    <form action="CompanyRegisterServlet" method="post" onsubmit="return validateForm();">
        <input type="text" name="name" placeholder="Company Name" id="name" required />
        <input type="email" name="email" placeholder="Company Email" id="email" required />
        <input type="password" name="password" placeholder="Password" id="password" required />
        <input type="text" name="hrName" placeholder="HR Name" id="hrName" required />
        <input type="text" name="phone" placeholder="Phone Number" id="phone" required />
        <input type="text" name="location" placeholder="Location" id="location" required />

        <button type="submit">Register</button>
    </form>

    <p class="login-link">
        Already registered? <a href="company_login.jsp">Login here</a>
    </p>
</div>

</body>
</html>
