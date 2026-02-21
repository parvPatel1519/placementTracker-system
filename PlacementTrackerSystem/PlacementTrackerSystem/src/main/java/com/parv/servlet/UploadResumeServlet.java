package com.parv.servlet;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.parv.Entities.Student;
import com.parv.utils.HibernateUtil;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import jakarta.servlet.http.Part;


@WebServlet("/UploadResumeServlet")
@MultipartConfig(
	    fileSizeThreshold = 1024 * 1024 * 1,   // 1MB
	    maxFileSize = 1024 * 1024 * 5,          // 5MB
	    maxRequestSize = 1024 * 1024 * 10       // 10MB
	)
public class UploadResumeServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	public UploadResumeServlet() {
		super();
		// TODO Auto-generated constructor stub
	}

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		HttpSession httpSession = request.getSession();
		Integer studentId = (Integer) httpSession.getAttribute("studentId");

		if (studentId == null) {
			response.sendRedirect("login.jsp");
			return;
		}

		Part filePart = request.getPart("resumeFile");
		String fileName = Paths.get(filePart.getSubmittedFileName()).getFileName().toString();

		String uploadPath = "F:/PlacementTrackerData/resumes";
		File uploadDir = new File(uploadPath);
		if (!uploadDir.exists()) {
			uploadDir.mkdir();
		}

		// Unique filename
		String uniqueFileName = studentId + "_" + System.currentTimeMillis() + "_" + fileName;
		String fileFullPath = uploadPath + File.separator + uniqueFileName;

		// Save file
		Files.copy(filePart.getInputStream(), Paths.get(fileFullPath));

		System.out.println("Resume upload path = " + uploadPath);
		// Save file path in database using Hibernate
		Session session = null;
		Transaction tx = null;

		try {
			session = HibernateUtil.getSessionFactory().openSession();
			tx = session.beginTransaction();

			Student student = session.get(Student.class, studentId);
			student.setResumePath("resumes/" + uniqueFileName);

			session.update(student);
			tx.commit();

		} catch (Exception e) {
			if (tx != null)
				tx.rollback();
			e.printStackTrace();
		} finally {
			if (session != null)
				session.close();
		}

		response.sendRedirect("uploadresume.jsp?success=1");
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
