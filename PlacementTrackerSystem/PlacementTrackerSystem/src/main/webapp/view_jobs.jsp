<%@ page language="java" contentType="text/html; charset=UTF-8"%>
<%@ page import="java.util.*, com.parv.Entities.*, com.parv.Dao.*"%>

<%
Admin admin = (Admin) session.getAttribute("admin");
if (admin == null) {
    response.sendRedirect("/PlacementTrackerSystem/admin-login.jsp");
    return;
}

JobDao dao = new JobDao();
List<Job> jobs = dao.getAllJobs();
%>

<!DOCTYPE html>
<html>
<head>
    <title>Placement Records</title>
    <link rel="stylesheet" href="css/admin.css">
</head>
<body>

<div class="container">
    <h2>All Placement Records</h2>

    <table border="1" width="100%" cellpadding="10">
        <tr>
            <th>Job ID</th>
            <th>Company Name</th>
            <th>Job Title</th>
            <th>Location</th>
            <th>Salary</th>
            <th>Last Date</th>
        </tr>

        <%
        if (jobs != null && !jobs.isEmpty()) {
            for (Job j : jobs) {
        %>
        <tr>
            <td><%= j.getId() %></td>
            <td><%= j.getCompany().getName()%></td>
            <td><%= j.getTitle() %></td>
            <td><%= j.getCompany().getLocation()%></td>
            <td><%= j.getPackageAmount() %></td>
            <td><%= j.getLastDate() %></td>
        </tr>
        <%
            }
        } else {
        %>
        <tr>
            <td colspan="6" align="center">No placement records found</td>
        </tr>
        <%
        }
        %>

    </table>

    <br>
    <a href="/PlacementTrackerSystem/admin-dashboard.jsp">Back to Dashboard</a>

</div>

</body>
</html>
