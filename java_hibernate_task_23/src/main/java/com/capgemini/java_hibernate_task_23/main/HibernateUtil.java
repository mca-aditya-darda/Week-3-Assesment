package com.capgemini.java_hibernate_task_23.main;

import jakarta.persistence.*;

public class HibernateUtil {

    private static EntityManagerFactory emf =
            Persistence.createEntityManagerFactory("coursePU");

    public static EntityManager getEntityManager(){
        return emf.createEntityManager();
    }
}