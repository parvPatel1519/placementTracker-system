package com.parv.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import com.parv.Dao.CompanyDao;
import com.parv.Entities.Company;


@WebServlet("/CompanyRegisterServlet")
public class CompanyRegisterServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
	  private CompanyDao companyDao = new CompanyDao();
    public CompanyRegisterServlet() {
        super();
   
    }

	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

        try {
            // 1. Read form data
            String name = request.getParameter("name");
            String email = request.getParameter("email");
            String password = request.getParameter("password");
            String hrName = request.getParameter("hrName");
            String phone = request.getParameter("phone");
            String location = request.getParameter("location");

            // 2. Check if company already exists
            Company existing = companyDao.getCompanyByEmail(email);
            if (existing != null) {
                response.sendRedirect("company_register.jsp?err=Email already registered");
                return;
            }

            // 3. Create Company object
            Company company = Company.builder()
                    .name(name)
                    .email(email)
                    .password(password)
                    .hrName(hrName)
                    .phone(phone)
                    .location(location)
                    .status("PENDING")
                    .build();

            // 4. Save to DB
            boolean saved = companyDao.saveCompany(company);

            if (saved) {
                response.sendRedirect("company_register.jsp?msg=Registration successful. Wait for admin approval.");
            } else {
                response.sendRedirect("company_register.jsp?err=Registration failed. Try again.");
            }

        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect("company_register.jsp?err=Server error occurred");
        }
	}

}
