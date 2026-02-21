package com.parv.servlet;

import java.io.IOException;

import com.parv.Dao.ApplicationDao;
import com.parv.Entities.Application;
import com.parv.Entities.Student;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/ApplyJobServlet")
public class ApplyJobServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		HttpSession session = request.getSession();
		Student student = (Student) session.getAttribute("student");

		if (student == null) {
			response.sendRedirect("login.jsp");
			return;
		}

		int jobId = Integer.parseInt(request.getParameter("jobId"));

		ApplicationDao dao = new ApplicationDao();

		if (dao.isAlreadyApplied(student.getId(), jobId)) {
			session.setAttribute("msg", "You have already applied for this drive.");
		} else {
			Application app = new Application();
			app.setStudentId(student.getId());
			app.setJobId(jobId);
			app.setStatus("Applied");

			dao.applyForJob(app);
			session.setAttribute("msg", "Application submitted successfully.");
		}

		response.sendRedirect("PlaceDrive.jsp");
	}

}
