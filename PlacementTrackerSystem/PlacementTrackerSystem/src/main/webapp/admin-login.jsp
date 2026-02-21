<%@ page language="java" contentType="text/html; charset=UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<title>Admin Login</title>
<link rel="stylesheet" href="css/admin-login.css">
</head>

<body>

	<div class="login-container">
		<h2>Admin Login</h2>

		<%
		String error = request.getParameter("error");
		if ("invalid".equals(error)) {
		%>
		<p class="error">Invalid Email or Password</p>
		<%
		}
		%>

		<form action="AdminLoginServlet" method="post">
			<label>Email</label> <input type="email" name="email" required>

			<label>Password</label> <input type="password" name="password"
				required>

			<button type="submit">Login</button>
		</form>
	</div>

</body>
</html>
