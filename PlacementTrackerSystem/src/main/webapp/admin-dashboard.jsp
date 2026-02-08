<%@ page language="java" contentType="text/html; charset=UTF-8" %>
<%@ page import="com.parv.Entities.*" %>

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
    <title>Admin Dashboard</title>
    <link rel="stylesheet" href="css/admin.css">
</head>

<body>
<div class="container">

    <h2>Welcome Admin, <%= admin.getName() %></h2>

    <div class="card">
        <a href="view-students.jsp">View All Students</a>
    </div>

    <div class="card">
        <a href="view-companies.jsp">View All Companies</a>
    </div>

    <div class="card">
        <a href="view-placements.jsp">View Placement Records</a>
    </div>

    <div class="card">
        <a href="<%=request.getContextPath() %>/adminLogout">Logout</a>
    </div>

</div>
</body>
</html>
