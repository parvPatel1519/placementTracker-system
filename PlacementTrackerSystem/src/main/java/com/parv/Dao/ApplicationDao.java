package com.parv.Dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import com.parv.Entities.Application;
import com.parv.utils.HibernateUtil;

public class ApplicationDao {

	public boolean isAlreadyApplied(int studentId, int jobId) {
		Session session = HibernateUtil.getSessionFactory().openSession();

		Query<Application> query = session.createQuery("from Application where studentId = :sid and jobId = :jid",
				Application.class);
		query.setParameter("sid", studentId);
		query.setParameter("jid", jobId);

		Application app = query.uniqueResult();
		session.close();

		return app != null;
	}

	public void applyForJob(Application app) {
		Session session = HibernateUtil.getSessionFactory().openSession();
		Transaction tx = session.beginTransaction();

		session.persist(app);

		tx.commit();
		session.close();
	}

	public List<Application> getApplicationsByStudent(int studentId) {
		Session session = HibernateUtil.getSessionFactory().openSession();

		Query<Application> query = session.createQuery("from Application where studentId = :sid", Application.class);

		query.setParameter("sid", studentId);

		List<Application> list = query.getResultList();
		session.close();

		return list;
	}

	public List<Application> getApplicationsByCompany(int companyId) {
		Session session = HibernateUtil.getSessionFactory().openSession();

		Query<Application> query = session.createQuery(
				"from Application where jobId in " + "(select j.id from Job j where j.company.id = :cid)",
				Application.class);

		query.setParameter("cid", companyId);

		List<Application> list = query.getResultList();
		session.close();

		return list;
	}
}