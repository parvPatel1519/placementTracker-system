package com.parv.Dao;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import com.parv.Entities.Admin;
import com.parv.utils.HibernateUtil;

public class AdminDao {

	public Admin login(String email, String password) {

		Admin admin = null;
		Transaction tx = null;
		Session session = null;

		try {
			session = HibernateUtil.getSessionFactory().openSession();
			tx = session.beginTransaction();

			String hql = "FROM Admin WHERE email = :email AND password = :password";
			Query<Admin> query = session.createQuery(hql, Admin.class);
			query.setParameter("email", email);
			query.setParameter("password", password);

			admin = query.uniqueResult();

			tx.commit();

		} catch (Exception e) {

			// 🔐 rollback ONLY if safe
			if (tx != null && tx.isActive()) {
				tx.rollback();
			}

			e.printStackTrace();

		} finally {

			if (session != null && session.isOpen()) {
				session.close();
			}
		}

		return admin;
	}
}
