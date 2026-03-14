package com.capgemini.java_hibernate_task_24.main;

import jakarta.persistence.*;

public class HibernateUtil {

    private static EntityManagerFactory emf =
            Persistence.createEntityManagerFactory("orderPU");

    public static EntityManager getEntityManager(){
        return emf.createEntityManager();
    }
}