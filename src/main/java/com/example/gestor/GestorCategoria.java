package com.example.gestor;

import java.util.ArrayList;
import java.util.List;

import com.example.model.Categoria;
import com.example.model.Producto;
import com.example.util.HibernateUtil;

import jakarta.persistence.*;

public class GestorCategoria {

    public void create(Categoria categoria) {
        EntityTransaction tx = null;
        try (EntityManager em = HibernateUtil.getEntityManager()) {
            tx = em.getTransaction();
            tx.begin();
            // comprobar si los valores no son nulos
            em.persist(categoria);
            tx.commit();
        } catch (Exception e) {
            if (tx != null && tx.isActive()) {
                tx.rollback();
            }
            System.out.println("Error creando la categoria: "+e.getMessage());
        }
    }

    public List<Categoria> getCategorias() {
        List<Categoria> categorias= new ArrayList<>();
        try (EntityManager em = HibernateUtil.getEntityManager()){
            categorias = em
                    .createQuery("SELECT a FROM Categoria a", Categoria.class)
                    .getResultList();
        } catch (Exception e) {
            System.out.println("Error mostrando todas las categorias");
        }
        return categorias;
    }

    public void mostrarProductos() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'mostrarProductos'");
    }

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
