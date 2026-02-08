package com.parv.Dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import com.parv.Entities.Student;
import com.parv.utils.HibernateUtil;

public class StudentDao {

	public boolean saveStudent(Student student) {

		Transaction tx = null;

		try (Session session = HibernateUtil.getSessionFactory().openSession()) {

			tx = session.beginTransaction();
			session.save(student);
			tx.commit();

			return true;

		} catch (Exception e) {

			/*
			 * if (tx != null && tx.isActive()) { tx.rollback(); // IMPORTANT: release DB
			 * lock }
			 */

			e.printStackTrace();
			return false;
		}
	}

	public Student login(String email, String password) {

		try (Session session = HibernateUtil.getSessionFactory().openSession()) {
			System.out.print("hello");
			return session.createQuery("from Student where email = :email and password = :password", Student.class)
					.setParameter("email", email).setParameter("password", password).uniqueResult();

		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}

	public Student getStudentById(int id) {

		try (Session session = HibernateUtil.getSessionFactory().openSession()) {
			return session.get(Student.class, id);
		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}

	public boolean updateStudent(Student student) {

		Transaction tx = null;

		try (Session session = HibernateUtil.getSessionFactory().openSession()) {

			tx = session.beginTransaction();
			session.merge(student);
			tx.commit();

			return true;

		} catch (Exception e) {

			if (tx != null) {
				tx.rollback();
			}

			e.printStackTrace();
			return false;
		}
	}

	public boolean updateResumePath(int studentId, String resumePath) {

		Transaction tx = null;

		try (Session session = HibernateUtil.getSessionFactory().openSession()) {

			tx = session.beginTransaction();

			Query<?> q = session.createQuery("update Student set resumePath = :path where id = :id");

			q.setParameter("path", resumePath);
			q.setParameter("id", studentId);

			int rows = q.executeUpdate();

			tx.commit();

			return rows > 0;

		} catch (Exception e) {

			if (tx != null) {
				tx.rollback();
			}

			e.printStackTrace();
			return false;
		}
	}

	public List<Student> getAllStudents() {

		List<Student> list = null;
		Transaction tx = null;

		try (Session session = HibernateUtil.getSessionFactory().openSession()) {

			tx = session.beginTransaction();
			list = session.createQuery("FROM Student", Student.class).list();
			tx.commit();

		} catch (Exception e) {
			if (tx != null)
				tx.rollback();
			e.printStackTrace();
		}

		return list;
	}

	public void deleteStudent(int id) {
		Transaction tx = null;
		try (Session session = HibernateUtil.getSessionFactory().openSession()) {
			tx = session.beginTransaction();

			Student s = session.get(Student.class, id);
			if (s != null)
				session.remove(s);
			;

			tx.commit();
		}
	}

}
