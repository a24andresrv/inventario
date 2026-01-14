package com.example.util;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

/**
 * Clase utilitaria para gestionar la conexión con Hibernate/JPA.
 * Proporciona métodos estáticos para obtener EntityManagers y cerrar la conexión.
 * 
 * @author Andrés
 * @version 1.0
 */
public class HibernateUtil {
    /** EntityManagerFactory único para toda la aplicación */
    public static EntityManagerFactory xestorEntidades = Persistence.createEntityManagerFactory("inventarioServizo");

    /**
     * Obtiene un nuevo EntityManager para interactuar con la base de datos.
     * 
     * @return EntityManager nuevo para realizar operaciones de persistencia
     */
    public static EntityManager getEntityManager() {
        return xestorEntidades.createEntityManager();
    }
    
    /**
     * Cierra el EntityManagerFactory si está abierto.
     * Debe llamarse al finalizar la aplicación para liberar recursos.
     */
    public static void close() {
        if (xestorEntidades.isOpen()) {
            xestorEntidades.close();
        }
    }
}
