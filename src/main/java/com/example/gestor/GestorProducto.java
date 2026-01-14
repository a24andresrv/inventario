package com.example.gestor;

import org.hibernate.Transaction;

import com.example.model.Categoria;
import com.example.model.Producto;
import com.example.util.HibernateUtil;

import jakarta.persistence.*;

/**
 * Clase gestora que maneja las operaciones CRUD para la entidad Producto.
 * Utiliza JPA/Hibernate para la persistencia de datos.
 * 
 * @author Andrés
 * @version 1.0
 */
public class GestorProducto {

    /**
     * Crea y persiste un nuevo producto en la base de datos.
     * Si el producto tiene una categoría asociada, se asegura de que esté gestionada por el EntityManager.
     * 
     * @param producto Producto a crear
     */
    public void create(Producto producto) {
        EntityTransaction tx = null;
        try (EntityManager em = HibernateUtil.getEntityManager()) {
            tx = em.getTransaction();
            tx.begin();
            
            // Si el producto tiene categoría, hacer merge para obtener la entidad gestionada
            if (producto.getCategoria() != null) {
                Categoria cat = em.merge(producto.getCategoria());
                producto.setCategoria(cat);
            }
            
            // Persistir el producto en la base de datos
            em.persist(producto);
            tx.commit();
        } catch (Exception e) {
            // Revertir la transacción en caso de error
            if (tx != null && tx.isActive()) {
                tx.rollback();
            }
            System.out.println("No se ha creado el producto: " + e.getMessage());
        }
    }
}