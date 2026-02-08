package com.parv.Dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import com.parv.Entities.Job;
import com.parv.utils.HibernateUtil;

public class JobDao {

	public void saveJob(Job job) {

		Transaction tx = null;

		try (Session session = HibernateUtil.getSessionFactory().openSession()) {

			tx = session.beginTransaction();

			session.persist(job);

			tx.commit();
		}
	}

	public List<Job> getJobsByCompany(int companyId) {

		try (Session session = HibernateUtil.getSessionFactory().openSession()) {

			return session.createQuery("from Job where company.id=:cid", Job.class).setParameter("cid", companyId)
					.list();
		}
	}

	// delete job
	public void deleteJob(int id) {

		Transaction tx = null;

		try (Session session = HibernateUtil.getSessionFactory().openSession()) {

			tx = session.beginTransaction();

			Job job = session.get(Job.class, id);

			if (job != null)
				session.remove(job);

			tx.commit();
		}
	}

	public List<Job> getAllJobs() {
		Session session = HibernateUtil.getSessionFactory().openSession();

		Query<Job> query = session.createQuery("from Job", Job.class);
		List<Job> jobList = query.getResultList();

		session.close();
		return jobList;
	}

	public Job getJobById(int jobId) {
		Session session = HibernateUtil.getSessionFactory().openSession();
		Job job = session.get(Job.class, jobId);
		session.close();
		return job;
	}
}
