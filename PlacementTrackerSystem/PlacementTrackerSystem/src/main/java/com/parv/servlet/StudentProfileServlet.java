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


@WebServlet("/StudentProfileServlet")
public class StudentProfileServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	
	  private StudentDao studentDAO = new StudentDao();
	public StudentProfileServlet() {
		super();
		// TODO Auto-generated constructor stub
	}

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		HttpSession session = request.getSession(false);

		// Session validation
		if (session == null || session.getAttribute("studentId") == null) {
			response.sendRedirect("login.jsp");
			return;
		}

		int studentId = (int) session.getAttribute("studentId");

		// Fetch student from DB
		Student student = studentDAO.getStudentById(studentId);

		// Send to JSP
		request.setAttribute("student", student);
		request.getRequestDispatcher("/student_profile.jsp").forward(request, response);
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
