package com.parv.servlet;

import java.io.IOException;

import com.parv.Dao.*;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/updateCompanyStatus")
public class CompanyStatusServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int companyId = Integer.parseInt(request.getParameter("id"));
        String status = request.getParameter("status");

        CompanyDao dao = new CompanyDao();
        dao.updateCompanyStatus(companyId, status);

        response.sendRedirect("/PlacementTrackerSystem/view-companies.jsp");
    }
}
