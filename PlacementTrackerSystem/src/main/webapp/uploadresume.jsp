<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%
    if (session.getAttribute("studentId") == null) {
        response.sendRedirect("login.jsp");
        return;
    }
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Upload Resume</title>

<link rel="stylesheet" href="css/uploadresume.css">
<script src="js/uploadresume.js"></script>

</head>
<body>

<div class="container">
    <h2>Upload Resume</h2>

    <% if (request.getParameter("success") != null) { %>
        <div class="msg">Resume uploaded successfully!</div>
    <% } %>

    <form action="UploadResumeServlet" method="post" enctype="multipart/form-data" onsubmit="return validateResume();">
        
        <label>Select Resume (PDF/DOC/DOCX only):</label>
        <input type="file" name="resumeFile" id="resumeFile" required>

        <button type="submit">Upload Resume</button>
    </form>
</div>

</body>
</html>
