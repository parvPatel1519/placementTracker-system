<%@ page contentType="text/html;charset=UTF-8" language="java"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
<title>Student Profile</title>

<!-- CSS file -->
<link rel="stylesheet" href="css/student_profile.css">
</head>
<body>
		
	<div class="container">
		<h2>Student Profile</h2>

		<c:if test="${student != null}">
			<table>
				<tr>
					<td><b>Name</b></td>
					<td>${student.name}</td>
				</tr>
				<tr>
					<td><b>Email</b></td>
					<td>${student.email}</td>
				</tr>
				<tr>
					<td><b>Phone</b></td>
					<td>${student.phone}</td>
				</tr>
				<tr>
					<td><b>Branch</b></td>
					<td>${student.branch}</td>
				</tr>
				<tr>
					<td><b>CGPA</b></td>
					<td>${student.cgpa}</td>
				</tr>
				<tr>
					<td><b>Skills</b></td>
					<td>${student.skills}</td>
				</tr>
				<c:if test="${not empty student.resumePath}">
					<tr>
						<td><b>Resume</b></td>
						<td><a href="downloadResume?sid=${student.id}" class="btn">Download</a>
						</td>
					</tr>
				</c:if>	
			</table>

			<div class="btn-group">
				<a href="editprofile.jsp" class="btn btn-green">Edit Profile</a> 
				<a href="uploadresume.jsp" class="btn">Upload Resume</a>
			</div>
		</c:if>

		<c:if test="${student == null}">
			<p>Unable to load profile.</p>
		</c:if>
	</div>

	<!-- JS file -->
	<script src="js/student_profile.js"></script>

</body>
</html>
