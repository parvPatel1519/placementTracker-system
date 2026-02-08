<%@ page import="java.util.*,com.parv.Entities.*,com.parv.Dao.*"%>

<%
Company company = (Company) session.getAttribute("company");

if (company == null) {
	response.sendRedirect("/PlacementTrackerSystem/company_login.jsp");
	return;
}

JobDao dao = new JobDao();
List<Job> jobs = dao.getJobsByCompany(company.getId());
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>View Drives</title>

<link rel="stylesheet" href="css/view_drives.css">

</head>
<body>

	<div class="container">

		<h2>Your Placement Drives</h2>

		<table>

			<tr>
				<th>Title</th>
				<th>Package</th>
				<th>CGPA</th>
				<th>Last Date</th>
				<th>Action</th>
			</tr>

			<%
			for (Job j : jobs) {
			%>

			<tr>
				<td><%=j.getTitle()%></td>
				<td><%=j.getPackageAmount()%> LPA</td>
				<td><%=j.getMinCgpa()%></td>
				<td><%=j.getLastDate()%></td>

				<td><a class="delete"
					href="/PlacementTrackerSystem/DeleteJobServlet?id=<%=j.getId()%>"
					onclick="return confirm('Delete this drive?')">Delete</a></td>
			</tr>

			<%
			}
			%>

		</table>

		<div class="back">
			<a href="company_dashboard.jsp">Back</a>
		</div>

	</div>

</body>
</html>
