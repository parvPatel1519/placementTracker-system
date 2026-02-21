<%@ page import="java.util.*, com.parv.Entities.*, com.parv.Dao.*"%>
<%@ page contentType="text/html;charset=UTF-8"%>

<%
Integer studentId = (Integer) session.getAttribute("studentId");
if (studentId == null) {
	response.sendRedirect("login.jsp");
	return;
}

ApplicationDao appDao = new ApplicationDao();
List<Application> apps = appDao.getApplicationsByStudent(studentId);

JobDao jobDao = new JobDao();
%>

<!DOCTYPE html>
<html>
<head>
<title>My Applications</title>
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
</style>
</head>
<body>

	<div class="navbar">
		<h2>My Applications</h2>
		<a href="student_dashboard.jsp">Back</a>
	</div>

	<div class="container">

		<table>
			<tr>
				<th>Company</th>
				<th>Role</th>
				<th>Package</th>
				<th>Status</th>
			</tr>

			<%
			for (Application app : apps) {
				Job job = jobDao.getJobById(app.getJobId());
			%>
			<tr>
				<td><%=job.getCompany().getName()%></td>
				<td><%=job.getTitle()%></td>
				<td><%=job.getPackageAmount()%> LPA</td>
				<td><%=app.getStatus()%></td>
			</tr>
			<%
			}
			%>

		</table>

	</div>
</body>
</html>
