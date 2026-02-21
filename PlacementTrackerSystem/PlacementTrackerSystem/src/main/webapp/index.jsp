<%@ page contentType="text/html;charset=UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<title>Placement Tracker System</title>
<link rel="stylesheet" href="css/index.css">
</head>
<body>

	<div class="navbar">
		<h1>Placement Tracker System</h1>
	</div>

	<div class="container">
		<h2>Welcome to Placement Tracker</h2>
		<p>Select your portal to continue</p>

		<div class="cards">

			<div class="card">
				<h3>Student</h3>
				<p>Login to apply for placement drives</p>
				<a href="/PlacementTrackerSystem/login.jsp">Student Login</a>
			</div>

			<div class="card">
				<h3>Company</h3>
				<p>Post jobs and manage drives</p>
				<a href="/PlacementTrackerSystem/company_login.jsp">Company
					Login</a>
			</div>

			<div class="card">
				<h3>Admin</h3>
				<p>Manage companies and students</p>
				<a href="/PlacementTrackerSystem/admin-login.jsp">Admin Login</a>
			</div>

		</div>
	</div>

	<footer>
		<p>© 2026 Placement Tracker System | Developed by WE4</p>
	</footer>

</body>
</html>
