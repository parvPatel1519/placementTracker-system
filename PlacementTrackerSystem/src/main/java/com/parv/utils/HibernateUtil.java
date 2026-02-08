package com.parv.utils;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;

public class HibernateUtil {
	// Single SessionFactory object for whole application
	private static SessionFactory sessionFactory;

	static {
		try {
			sessionFactory = new Configuration().configure("hibernate.cfg.xml") // loads from src/main/resources
					.buildSessionFactory();
			System.out.println("Loaded entities: " + sessionFactory.getMetamodel().getEntities());
		} catch (Exception e) {
			e.printStackTrace();
			throw new ExceptionInInitializerError("SessionFactory creation failed");
		}
	}

	// Provide SessionFactory to DAO classes
	public static SessionFactory getSessionFactory() {
		return sessionFactory;
	}
}
