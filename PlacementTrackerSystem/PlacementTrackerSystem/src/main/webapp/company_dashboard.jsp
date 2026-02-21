<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>

<%@ page import="com.parv.Entities.*"%>

<%
Company company = (Company) session.getAttribute("company");
if (company == null) {
	response.sendRedirect("/PlacementTrackerSystem/company_login.jsp");
	return;
}
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Company Dashboard</title>

<link rel="stylesheet" href="css/company_dashboard.css">

</head>
<body>

	<div class="navbar">
		<span>Welcome, <%=company.getName()%></span>

		<div class="nav-links">
			<a href="/PlacementTrackerSystem/index.jsp">Home</a> <a
				href="PlacementTrackerSystem/company_logout.jsp">Logout</a>
		</div>
	</div>

	<div class="container">
		<h2>Company Dashboard</h2>

		<div class="cards">

			<div class="card">
				<h3>Post Job</h3>
				<p>Create new placement drive</p>
				<a href="/PlacementTrackerSystem/post-job.jsp">Open</a>
			</div>

			<div class="card">
				<h3>View Drives</h3>
				<p>Your active job posts</p>
				<a href="/PlacementTrackerSystem/view_drives.jsp">Open</a>
			</div>

			<div class="card">
				<h3>Applicants</h3>
				<p>View applied students</p>
				<a href="/PlacementTrackerSystem/view_applicants.jsp">Open</a>
			</div>

			<div class="card">
				<h3>Profile</h3>
				<p>Edit company details</p>
				<a href="/PlacementTrackerSystem/update_company_profile.jsp">Open</a>
			</div>

		</div>
	</div>

</body>
</html>
