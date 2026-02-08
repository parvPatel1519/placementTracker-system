package com.parv.servlet;

import java.io.IOException;

import com.parv.Dao.StudentDao;
import com.parv.Entities.Student;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;


/**
 * Servlet implementation class register
 */
@WebServlet("/register")
public class register extends HttpServlet {
	private static final long serialVersionUID = 1L;

    /**
     * Default constructor. 
     */
    public register() {
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		doPost(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        String name = req.getParameter("name");
        String email = req.getParameter("email");
        String password = req.getParameter("password");
        String branch = req.getParameter("branch");
        String phone = req.getParameter("phone");
        String cgpaStr = req.getParameter("cgpa");
        String skills = req.getParameter("skills");
        String semester = req.getParameter("semester");
        
        
        double cgpa = 0;
        if (cgpaStr != null && !cgpaStr.isEmpty()) {
            cgpa = Double.parseDouble(cgpaStr);
        }

        // 2. Create Student entity
        Student student = new Student();
        student.setName(name);
        student.setPassword(password);
        student.setEmail(email);
        student.setPhone(phone);
        student.setBranch(branch);
        student.setCgpa(cgpa);
        student.setSkills(skills);
        student.setSemester(semester);
        
        StudentDao dao = new StudentDao();
        dao.saveStudent(student);
        
        res.sendRedirect("login.jsp");
	}

}
