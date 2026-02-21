<%@ page language="java" contentType="text/html; charset=UTF-8"%>
<%@ page import="java.util.*, com.parv.Entities.*, com.parv.Dao.*"%>

<%
if (session.getAttribute("admin") == null) {
	response.sendRedirect("/PlacementTrackerSystem/admin-login.jsp");
	return;
}

CompanyDao dao = new CompanyDao();
List<Company> companies = dao.getAllCompanies();
%>

<!DOCTYPE html>
<html>
<head>
<title>View Companies</title>
<link rel="stylesheet" href="css/view-companies.css">
</head>

<body>
	<div class="container">

		<h2>All Registered Companies</h2>

		<table>
			<tr>
				<th>ID</th>
				<th>Company Name</th>
				<th>Email</th>
				<th>Location</th>
				<th>Status</th>
				<th>Action</th>
			</tr>

			<%
			for (Company c : companies) {
			%>
			<tr>
				<td><%=c.getId()%></td>
				<td><%=c.getName()%></td>
				<td><%=c.getEmail()%></td>
				<td><%=c.getLocation()%></td>
				<td><%=c.getStatus()%></td>
				<td>
					<%
					if ("PENDING".equals(c.getStatus())) {
					%> <a
					href="<%=request.getContextPath()%>/updateCompanyStatus?id=<%=c.getId()%>&status=APPROVED">
						✅ Approve </a> | <a
					href="<%=request.getContextPath()%>/updateCompanyStatus?id=<%=c.getId()%>&status=REJECTED">
						❌ Reject </a> <%
 } else {
 %> <b><%=c.getStatus()%></b> <%
 }
 %>
				</td>
			</tr>
			<%
			}
			%>
		</table>

		<a class="back-link" href="admin-dashboard.jsp">⬅ Back to
			Dashboard</a>

	</div>
</body>
</html>
