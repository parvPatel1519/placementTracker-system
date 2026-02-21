package com.parv.servlet;

import java.io.IOException;

import com.parv.Dao.StudentDao;
import com.parv.Entities.Student;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/login")
public class login extends HttpServlet {
	private static final long serialVersionUID = 1L;

	public login() {
		// TODO Auto-generated constructor stub
	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {

		// 1. Read login form data
		String email = req.getParameter("email");
		String password = req.getParameter("password");

		// 2. Validate using Hibernate
		StudentDao dao = new StudentDao();
		Student student = dao.login(email, password);

		// 3. Check login result
		if (student != null) {

			HttpSession session = req.getSession();
			session.setAttribute("student", student);
			session.setAttribute("studentId", student.getId());

			// Redirect to dashboard
			res.sendRedirect("student_dashboard.jsp");

		} else {
			// Invalid login
			res.sendRedirect("login.jsp?error=invalid");
		}
	}

}
