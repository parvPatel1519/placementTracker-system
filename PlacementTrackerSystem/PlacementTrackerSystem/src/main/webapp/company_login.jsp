<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Company Login</title>

<link rel="stylesheet" href="css/company_login.css">
<script src="js/company_login.js" defer></script>

</head>
<body>

	<div class="container">
		<h2>Company Login</h2>

		<%
		String msg = request.getParameter("msg");
		String err = request.getParameter("err");
		if (msg != null) {
		%>
		<div class="msg"><%=msg%></div>
		<%
		}
		if (err != null) {
		%>
		<div class="error"><%=err%></div>
		<%
		}
		%>

		<form action="CompanyLoginServlet" method="post"
			onsubmit="return validateLogin();">
			<input type="email" name="email" id="email"
				placeholder="Company Email" required /> <input type="password"
				name="password" id="password" placeholder="Password" required />

			<button type="submit">Login</button>
		</form>

		<p class="register-link">
			New company? <a href="company_register.jsp">Register here</a>
		</p>
	</div>

</body>
</html>
