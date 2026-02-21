package com.parv.servlet;

import java.io.IOException;

import com.parv.Dao.CompanyDao;
import com.parv.Entities.Company;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/UpdateCompanyServlet")
public class UpdateCompanyServlet extends HttpServlet {

	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {

		Company company = (Company) req.getSession().getAttribute("company");

		company.setName(req.getParameter("name"));
		company.setEmail(req.getParameter("email"));
		company.setPhone(req.getParameter("contact"));
		company.setPassword(req.getParameter("password"));

		new CompanyDao().updateCompany(company);

		req.getSession().setAttribute("company", company);

		resp.sendRedirect("company_dashboard.jsp");
	}
}
