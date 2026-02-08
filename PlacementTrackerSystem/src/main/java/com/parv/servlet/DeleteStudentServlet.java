package com.parv.servlet;

import java.io.IOException;

import com.parv.Dao.*;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/DeleteStudentServlet")
public class DeleteStudentServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        int id = Integer.parseInt(req.getParameter("id"));
        System.out.print("Here..");
        StudentDao dao = new StudentDao();
        dao.deleteStudent(id);

        resp.sendRedirect("view-students.jsp");
    }
}
