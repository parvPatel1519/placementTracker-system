<%@ page import="java.util.*, com.parv.Entities.*, com.parv.Dao.*" %>
<%@ page contentType="text/html;charset=UTF-8" %>

<%
    Company company = (Company) session.getAttribute("company");
    if(company == null){
        response.sendRedirect("company_login.jsp");
        return;
    }

    ApplicationDao appDao = new ApplicationDao();
    List<Application> apps = appDao.getApplicationsByCompany(company.getId());

    JobDao jobDao = new JobDao();
    StudentDao studentDao = new StudentDao();
%>

<!DOCTYPE html>
<html>
<head>
    <title>Applicants</title>
    <link rel="stylesheet" href="css/company_dashboard.css">
    <style>
        table {
            width: 100%;
            border-collapse: collapse;
            background: white;
        }
        th, td {
            padding: 10px;
            border: 1px solid #ccc;
            text-align: center;
        }
        th {
            background: #2c3e50;
            color: white;
        }
    </style>
</head>
<body>

<div class="navbar">
    <span>Applicants - <%= company.getName() %></span>
    <a href="company_dashboard.jsp">Back</a>
</div>

<div class="container">
    <h2>Applied Students</h2>

    <table>
        <tr>
            <th>Student Name</th>
            <th>Email</th>
            <th>Job Role</th>
            <th>Package</th>
            <th>Status</th>
        </tr>

<%
    for(Application app : apps){
        Student student = studentDao.getStudentById(app.getStudentId());
        Job job = jobDao.getJobById(app.getJobId());
%>
        <tr>
            <td><%= student.getName() %></td>
            <td><%= student.getEmail() %></td>
            <td><%= job.getTitle() %></td>
            <td><%= job.getPackageAmount() %> LPA</td>
            <td><%= app.getStatus() %></td>
        </tr>
<%
    }
%>

    </table>
</div>

</body>
</html>
