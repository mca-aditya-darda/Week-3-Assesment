package com.capgemini.java_hibernate_task_22.main;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class HibernateUtil {

	private static EntityManagerFactory emf =
			Persistence.createEntityManagerFactory("gymPU");

	public static EntityManager getEntityManager() {
		return emf.createEntityManager();
	}
}