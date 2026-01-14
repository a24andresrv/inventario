package com.example.gestor;

import org.hibernate.Transaction;

import com.example.model.Categoria;
import com.example.model.Producto;
import com.example.util.HibernateUtil;

import jakarta.persistence.*;

public class GestorProducto {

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
            
            em.persist(producto);
            tx.commit();
        } catch (Exception e) {
            if (tx != null && tx.isActive()) {
                tx.rollback();
            }
            System.out.println("No se ha creado el producto: "+e.getMessage());
        }
    }
}