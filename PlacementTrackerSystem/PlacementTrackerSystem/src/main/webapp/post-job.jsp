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
<title>Create Drive</title>

<link rel="stylesheet" href="css/post_job.css">

</head>

<body>

	<div class="container">

		<h2>Create Placement Drive</h2>

		<form action="PostJobServlet" method="post">

			<label>Title</label> <input type="text" name="title" required>

			<label>Description</label>
			<textarea name="desc" required></textarea>

			<label>Package (LPA)</label> <input type="number" name="package"
				required> <label>Minimum CGPA</label> <input type="number"
				step="0.1" name="cgpa" required> <label>Last Date</label> <input
				type="date" name="date" required>

			<button type="submit">Create Drive</button>

		</form>

		<div class="back">
			<a href="company_dashboard.jsp">⬅ Back to Dashboard</a>
		</div>

	</div>

</body>
</html>
