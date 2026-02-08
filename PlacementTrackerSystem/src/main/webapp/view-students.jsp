<%@ page import="java.util.*,com.parv.Entities.*,com.parv.Dao.*"%>

<%
StudentDao dao = new StudentDao();
List<Student> students = dao.getAllStudents();
%>

<!DOCTYPE html>
<html>
<head>
<title>Manage Students</title>
<link rel="stylesheet" href="css/viewAll-students.css">
<body>

	<h2 style="text-align: center; color: white;">All Students</h2>

	<table border="1">
		<tr>
			<th>ID</th>
			<th>Name</th>
			<th>Email</th>
			<th>Branch</th>
			<th>CGPA</th>
			<th>Action</th>
		</tr>

		<%
		for (Student s : students) {
		%>
		<tr>
			<td><%=s.getId()%></td>
			<td><%=s.getName()%></td>
			<td><%=s.getEmail()%></td>
			<td><%=s.getBranch()%></td>
			<td><%=s.getCgpa()%></td>

			<td><a class="btn delete"
				href="<%=request.getContextPath()%>/DeleteStudentServlet?id=<%=s.getId()%>"
				onclick="return confirm('Delete student?')">Delete</a></td>
		</tr>
		<%
		}
		%>

	</table>

</body>
</html>
