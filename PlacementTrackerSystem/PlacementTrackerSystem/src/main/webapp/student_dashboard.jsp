
<%@ page contentType="text/html;charset=UTF-8"%>
<%
if (session.getAttribute("studentId") == null) {
	response.sendRedirect("login.jsp");
	return;
}
%>
<!DOCTYPE html>
<html>
<head>
<title>Student Dashboard</title>
<link rel="stylesheet" href="css/student_dashboard.css">
</head>
<body>

	<div class="navbar">
		<h2>Placement Tracker - Student Panel</h2>
		<a href="logout">Logout</a>
	</div>

	<div class="container">
		<h3>Welcome, "${student.name}"👋</h3>

		<div class="cards">

			<div class="card">
				<h4>My Profile</h4>
				<p>View and update your personal details</p>
				<a href="/PlacementTrackerSystem/student_profile.jsp">Open</a>
			</div>

			<div class="card">
				<h4>Upload Resume</h4>
				<p>Upload your latest resume (PDF)</p>
				<a href="/PlacementTrackerSystem/uploadresume.jsp">Upload</a>
			</div>

			<div class="card">
				<h4>Placement Drives</h4>
				<p>View and apply for drives</p>
				<a href="/PlacementTrackerSystem/PlaceDrive.jsp">View</a>
			</div>

			<div class="card">
				<h4>Application Status</h4>
				<p>Track your applications</p>
				<a href="/PlacementTrackerSystem/MyApplication.jsp">Track</a>
			</div>
		</div>
	</div>

	<script src="js/student_dashboard.js"></script>
</body>
</html>