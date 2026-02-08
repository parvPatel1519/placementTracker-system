package com.parv.servlet;

import java.io.IOException;

import com.parv.Dao.CompanyDao;
import com.parv.Entities.Company;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;


@WebServlet("/CompanyLoginServlet")
public class CompanyLoginServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private CompanyDao companyDao = new CompanyDao();
	public CompanyLoginServlet() {
		super();

	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		try {
			String email = request.getParameter("email");
			String password = request.getParameter("password");

			// Validate login
			Company company = companyDao.login(email, password);

			if (company == null) {
				response.sendRedirect("company_login.jsp?err=Invalid credentials or not approved yet");
				return;
			}

			
			HttpSession session = request.getSession();
			session.setAttribute("company", company);
			session.setMaxInactiveInterval(30 * 60); 

			
			response.sendRedirect("company_dashboard.jsp");

		} catch (Exception e) {
			e.printStackTrace();
			response.sendRedirect("company_login.jsp?err=Server error");
		}
	}

}
