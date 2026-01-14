package com.example.util;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class HibernateUtil {
    public static EntityManagerFactory xestorEntidades= Persistence.createEntityManagerFactory("inventarioServizo");

    public static EntityManager getEntityManager(){
        return xestorEntidades.createEntityManager();
    }
    public static void close(){
        if (xestorEntidades.isOpen()) {
            xestorEntidades.close();
        }
    }
}
