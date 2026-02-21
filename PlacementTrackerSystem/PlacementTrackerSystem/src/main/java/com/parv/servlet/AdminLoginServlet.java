package com.parv.servlet;

import java.io.IOException;

import com.parv.Dao.AdminDao;
import com.parv.Entities.Admin;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/AdminLoginServlet")
public class AdminLoginServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;

	public AdminLoginServlet() {
		super();

	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		doPost(request, response);
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		String email = request.getParameter("email");
		String password = request.getParameter("password");

		AdminDao adminDAO = new AdminDao();
		Admin admin = adminDAO.login(email, password);

		if (admin != null) {
			HttpSession session = request.getSession();
			session.setAttribute("admin", admin);

			response.sendRedirect("admin-dashboard.jsp");
		} else {
			response.sendRedirect("admin-login.jsp?error=invalid");
		}
	}

}
