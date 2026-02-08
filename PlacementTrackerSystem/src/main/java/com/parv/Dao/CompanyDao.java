package com.parv.Dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import com.parv.Entities.Company;
import com.parv.utils.HibernateUtil;

public class CompanyDao {

	public boolean saveCompany(Company company) {
		Transaction tx = null;
		try (Session session = HibernateUtil.getSessionFactory().openSession()) {

			tx = session.beginTransaction();
			session.persist(company);
			tx.commit();
			return true;

		} catch (Exception e) {
			if (tx != null)
				tx.rollback();
			e.printStackTrace();
			return false;
		}
	}

	public Company getCompanyByEmail(String email) {
		try (Session session = HibernateUtil.getSessionFactory().openSession()) {

			Query<Company> query = session.createQuery("FROM Company WHERE email = :email", Company.class);
			query.setParameter("email", email);

			return query.uniqueResult();

		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}

	// Login validation (only APPROVED companies)
	public Company login(String email, String password) {
		try (Session session = HibernateUtil.getSessionFactory().openSession()) {

			Query<Company> query = session.createQuery(
					"FROM Company WHERE email = :email AND password = :password AND status = 'APPROVED'",
					Company.class);

			query.setParameter("email", email);
			query.setParameter("password", password);

			return query.uniqueResult();

		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}

	public List<Company> getAllCompanies() {

		List<Company> companies = null;
		Transaction tx = null;

		try (Session session = HibernateUtil.getSessionFactory().openSession()) {

			tx = session.beginTransaction();
			companies = session.createQuery("FROM Company", Company.class).list();
			tx.commit();

		} catch (Exception e) {
			if (tx != null)
				tx.rollback();
			e.printStackTrace();
		}

		return companies;
	}

	public void updateCompanyStatus(int companyId, String status) {

		Transaction tx = null;

		try (Session session = HibernateUtil.getSessionFactory().openSession()) {

			tx = session.beginTransaction();

			Company company = session.get(Company.class, companyId);
			if (company != null) {
				company.setStatus(status);
				session.update(company);
			}

			tx.commit();

		} catch (Exception e) {
			if (tx != null)
				tx.rollback();
			e.printStackTrace();
		}
	}

	public void updateCompany(Company company) {

		Transaction tx = null;

		try (Session session = HibernateUtil.getSessionFactory().openSession()) {

			tx = session.beginTransaction();

			session.merge(company);

			tx.commit();
		}
	}

}
