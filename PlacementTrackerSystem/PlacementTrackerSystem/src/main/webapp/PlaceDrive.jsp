<%@ page import="java.util.*, com.parv.Entities.*, com.parv.Dao.*"%>
<%@ page contentType="text/html;charset=UTF-8"%>

<%
if (session.getAttribute("studentId") == null) {
	response.sendRedirect("login.jsp");
	return;
}

JobDao jobDao = new JobDao();
List<Job> jobs = jobDao.getAllJobs();
%>

<%
Admin admin = (Admin) session.getAttribute("admin");
if (admin == null) {
    response.sendRedirect("/PlacementTrackerSystem/admin-login.jsp");
    return;
}
%>

<!DOCTYPE html>
<html>
<head>
<title>Placement Drives</title>
<link rel="stylesheet" href="css/student_dashboard.css">
<style>
table {
	width: 100%;
	border-collapse: collapse;
	background: white;
}

th, td {
	padding: 10px;
	border: 1px solid #ccc;
	text-align: center;
}

th {
	background: #2c3e50;
	color: white;
}

.apply-btn {
	padding: 6px 12px;
	background: green;
	color: white;
	text-decoration: none;
	border-radius: 4px;
}
</style>
</head>
<body>

	<div class="navbar">
		<h2>Placement Drives</h2>
		<a href="student_dashboard.jsp">Back</a>
	</div>

	<div class="container">

		<%
		String msg = (String) session.getAttribute("msg");
		if (msg != null) {
		%>
		<p style="color: green;"><%=msg%></p>
		<%
		session.removeAttribute("msg");
		}
		%>

		<table>
			<tr>
				<th>Company</th>
				<th>Role</th>
				<th>Location</th>
				<th>Salary</th>
				<th>Action</th>
			</tr>

			<%
			for (Job job : jobs) {
			%>
			<tr>
				<td><%=job.getCompany().getName()%></td>
				<td><%=job.getTitle()%></td>
				<td><%=job.getCompany().getLocation()%></td>
				<td><%=job.getPackageAmount()%></td>
				<td><a href="ApplyJobServlet?jobId=<%=job.getId()%>"
					class="apply-btn">Apply</a></td>
			</tr>
			<%
			}
			%>
		</table>

	</div>
</body>
</html>
