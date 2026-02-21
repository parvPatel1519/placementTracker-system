package com.parv.servlet;

import java.io.IOException;

import org.hibernate.Session;

import com.parv.utils.HibernateUtil;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/init")
public class HibernateInitServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    
    public HibernateInitServlet() {
        super();
        
    }

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

      
        Session session = HibernateUtil.getSessionFactory().openSession();
        session.close();

        response.getWriter().println("Hibernate initialized. Tables created.");
	}

	
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	
		doGet(request, response);
	}

}
