<%@ page import="com.parv.Entities.Student"%>
<%
Student student = (Student) session.getAttribute("student");
if (student == null) {
	response.sendRedirect("login.jsp");
	return;
}
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Edit Profile</title>
</head>
	<link rel="stylesheet" href="css/editprofile.css">
<script src="js/editprofile.js"></script>
<body>

	<h2>Edit Profile</h2>

	<form action="editProfile" method="post">

		<input type="hidden" name="id" value="<%=student.getId()%>">

		Name: <input type="text" name="name" value="<%=student.getName()%>"
			required><br>
		<br> Branch: <input type="text" name="branch"
			value="<%=student.getBranch()%>" required><br>
		<br> CGPA: <input type="text" name="cgpa"
			value="<%=student.getCgpa()%>" required><br>
		<br> Skills: <input type="text" name="skills"
			value="<%=student.getSkills()%>"><br>
		<br>

		<button type="submit">Update</button>

	</form>

</body>
</html>
