package com.parv.servlet;

import java.io.IOException;

import com.parv.Dao.JobDao;
import com.parv.Entities.Company;
import com.parv.Entities.Job;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/PostJobServlet")
public class PostJobServlet extends HttpServlet {

	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws IOException {

		Company company = (Company) req.getSession().getAttribute("company");

		Job job = new Job();

		job.setTitle(req.getParameter("title"));
		job.setDescription(req.getParameter("desc"));
		job.setPackageAmount(Double.parseDouble(req.getParameter("package")));
		job.setMinCgpa(Double.parseDouble(req.getParameter("cgpa")));
		job.setLastDate(java.sql.Date.valueOf(req.getParameter("date")));
		job.setCompany(company);

		new JobDao().saveJob(job);

		resp.sendRedirect("company_dashboard.jsp");
	}
}
