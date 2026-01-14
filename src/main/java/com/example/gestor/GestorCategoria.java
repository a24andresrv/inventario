package com.example.gestor;

import java.util.ArrayList;
import java.util.List;

import com.example.model.Categoria;
import com.example.model.Producto;
import com.example.util.HibernateUtil;

import jakarta.persistence.*;

/**
 * Clase gestora que maneja las operaciones CRUD para la entidad Categoria.
 * Utiliza JPA/Hibernate para la persistencia de datos.
 * 
 * @author Andrés
 * @version 1.0
 */
public class GestorCategoria {

    /**
     * Crea y persiste una nueva categoría en la base de datos.
     * 
     * @param categoria Categoría a crear
     */
    public void create(Categoria categoria) {
        EntityTransaction tx = null;
        try (EntityManager em = HibernateUtil.getEntityManager()) {
            tx = em.getTransaction();
            tx.begin();
            
            // Persistir la categoría en la base de datos
            em.persist(categoria);
            tx.commit();
        } catch (Exception e) {
            // Revertir la transacción en caso de error
            if (tx != null && tx.isActive()) {
                tx.rollback();
            }
            System.out.println("Error creando la categoria: " + e.getMessage());
        }
    }

    /**
     * Obtiene todas las categorías de la base de datos.
     * 
     * @return Lista de todas las categorías, o lista vacía si hay error
     */
    public List<Categoria> getCategorias() {
        List<Categoria> categorias = new ArrayList<>();
        try (EntityManager em = HibernateUtil.getEntityManager()) {
            categorias = em
                    .createQuery("SELECT a FROM Categoria a", Categoria.class)
                    .getResultList();
        } catch (Exception e) {
            System.out.println("Error mostrando todas las categorias");
        }
        return categorias;
    }

    /**
     * Muestra los productos de una categoría específica.
     * Método pendiente de implementar.
     */
    public void mostrarProductos() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'mostrarProductos'");
    }

    /**
     * Actualiza la lista de productos de una categoría específica.
     * Primero obtiene la categoría gestionada desde la BD, luego limpia sus productos
     * y añade los nuevos estableciendo la relación bidireccional.
     * 
     * @param categoria Categoría a actualizar (puede estar detached)
     * @param productos Nueva lista de productos a asociar
     */
    public void updateLista(Categoria categoria, List<Producto> productos) {
        EntityTransaction tx = null;
        try (EntityManager em = HibernateUtil.getEntityManager()) {
            tx = em.getTransaction();
            tx.begin();
            
            // Obtener la categoría gestionada (attached) desde la BD
            Categoria categoriaGestionada = em.find(Categoria.class, categoria.getId());
            
            // Limpiar productos existentes
            categoriaGestionada.getProductos().clear();
            
            // Añadir nuevos productos con la relación bidireccional
            for (Producto p : productos) {
                p.setCategoria(categoriaGestionada);
                categoriaGestionada.getProductos().add(p);
                em.merge(p);
            }
            
            tx.commit();
        } catch (Exception e) {
            if (tx != null && tx.isActive()) {
                tx.rollback();
            }
            System.out.println("Error actualizando la lista de productos de la categoria " + categoria + " : " + e.getMessage());
        }
    }

}
