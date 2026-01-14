package com.example.model;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.*;

/**
 * Entidad JPA que representa una categoría de productos en el inventario.
 * Mantiene una relación OneToMany con Producto.
 * 
 * @author Andrés
 * @version 1.0
 */
@Entity 
public class Categoria {
    /** Identificador único de la categoría, generado automáticamente */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    
    /** Nombre de la categoría */
    private String nombre;
    
    /** Descripción de la categoría */
    private String descripcion;
    
    /** Lista de productos que pertenecen a esta categoría (relación OneToMany) */
    @OneToMany(mappedBy = "categoria")
    private List<Producto> productos = new ArrayList<>();
    
    /**
     * Constructor por defecto requerido por JPA.
     */
    public Categoria() {}
    
    /**
     * Constructor que inicializa una categoría con nombre, descripción y lista de productos.
     * 
     * @param nombre Nombre de la categoría
     * @param descripcion Descripción de la categoría
     * @param productos Lista inicial de productos
     */
    public Categoria(String nombre, String descripcion, List<Producto> productos) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.productos = productos;
    }
    
    // Getters y Setters
    
    /**
     * Obtiene el ID de la categoría.
     * @return ID de la categoría
     */
    public Integer getId() {
        return id;
    }
    
    /**
     * Establece el ID de la categoría.
     * @param id ID de la categoría
     */
    public void setId(Integer id) {
        this.id = id;
    }
    
    /**
     * Obtiene el nombre de la categoría.
     * @return Nombre de la categoría
     */
    public String getNombre() {
        return nombre;
    }
    
    /**
     * Establece el nombre de la categoría.
     * @param nombre Nombre de la categoría
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
    /**
     * Obtiene la descripción de la categoría.
     * @return Descripción de la categoría
     */
    public String getDescripcion() {
        return descripcion;
    }
    
    /**
     * Establece la descripción de la categoría.
     * @param descripicion Descripción de la categoría
     */
    public void setDescripcion(String descripicion) {
        this.descripcion = descripicion;
    }
    
    /**
     * Obtiene la lista de productos de la categoría.
     * @return Lista de productos
     */
    public List<Producto> getProductos() {
        return productos;
    }
    
    /**
     * Establece la lista de productos de la categoría.
     * @param productos Lista de productos
     */
    public void setProductos(List<Producto> productos) {
        this.productos = productos;
    }
}
