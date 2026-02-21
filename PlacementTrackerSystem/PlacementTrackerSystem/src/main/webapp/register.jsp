<%@ page contentType="text/html;charset=UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<title>Student Registration</title>
<link rel="stylesheet" href="css/register.css">
</head>
<body>

	<div class="container">
		<h2>Student Registration</h2>

		<form action="register" method="post">

			<label>Full Name</label> <input type="text" name="name" required>

			<label>Email</label> <input type="email" name="email" required>

			<label>Password</label>
			 <input type="password" name="password"
				required> 
				<label>Phone</label>
				 <input type="text"
				name="phone"> 
				
				<label>Branch</label>
				<select name="branch" required>
				<option value="">-- Select Branch --</option>
				<option value="IT">Information Technology</option>
				<option value="CSE">Computer Science</option>
				<option value="CE">Computer Engineering</option>
				<option value="EC">Electronics & Communication</option>
				<option value="ME">Mechanical</option>
				<option value="Civil">Civil</option>
			</select> 
			
			
			<label>Semester</label>
			 <select name="semester" required>
				<option value="">-- Select Semester --</option>
				<option value="7">7</option>
				<option value="8">8</option>
			</select> 
			
				
			<label>CGPA</label> <input type="number" step="0.01" name="cgpa">
			<label>Skills</label>
			<textarea name="skills"></textarea>

			<button type="submit">Register</button>

			<p class="login-link">
				Already have an account? <a href="login.jsp">Login here</a>
			</p>

		</form>
	</div>

	<script src="js/register.js"></script>
</body>
</html>
