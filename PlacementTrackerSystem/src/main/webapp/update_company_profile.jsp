<%@ page import="com.parv.Entities.Company" %>

<%
Company company = (Company) session.getAttribute("company");

if(company == null){
    response.sendRedirect("../company_login.jsp");
    return;
}
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Company Profile</title>

<link rel="stylesheet" href="css/profile.css">

</head>

<body>

<div class="container">

<h2>Edit Company Profile</h2>

<form action="UpdateCompanyServlet" method="post">

<label>Company Name</label>
<input type="text" name="name" value="<%=company.getName()%>" required>

<label>Email</label>
<input type="email" name="email" value="<%=company.getEmail()%>" required>

<label>Contact Person</label>
<input type="text" name="contact" value="<%=company.getPhone()%>" required>

<label>Password</label>
<input type="password" name="password" value="<%=company.getPassword()%>" required>

<button type="submit">Update Profile</button>

</form>

<div class="back">
<a href="company_dashboard.jsp">Back to Dashboard</a>
</div>

</div>

</body>
</html>
