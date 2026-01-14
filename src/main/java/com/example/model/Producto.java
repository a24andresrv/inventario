package com.example.model;

import java.util.Date;

import jakarta.persistence.*;

/**
 * Entidad JPA que representa un producto en el inventario.
 * Mantiene una relación ManyToOne con Categoria.
 * 
 * @author Andrés
 * @version 1.0
 */
@Entity
public class Producto {
    /** Identificador único del producto, generado automáticamente */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    
    /** Nombre del producto */
    private String nombre;
    
    /** Precio del producto */
    private Double precio;
    
    /** Fecha de alta del producto en el sistema */
    private Date fechaAlta;

    /** Categoría a la que pertenece el producto (relación ManyToOne) */
    @ManyToOne
    @JoinColumn(name = "categoria_id")
    private Categoria categoria;

    /**
     * Constructor por defecto requerido por JPA.
     */
    public Producto() {}
    
    /**
     * Constructor que inicializa un producto con nombre y precio.
     * La fecha de alta se establece automáticamente a la fecha actual.
     * 
     * @param nombre Nombre del producto
     * @param precio Precio del producto
     */
    public Producto(String nombre, Double precio) {
        this.nombre = nombre;
        this.precio = precio;
        this.fechaAlta = new Date();
    }
    
    // Getters y Setters
    
    /**
     * Obtiene el ID del producto.
     * @return ID del producto
     */
    public Integer getId() {
        return id;
    }
    
    /**
     * Establece el ID del producto.
     * @param id ID del producto
     */
    public void setId(Integer id) {
        this.id = id;
    }
    
    /**
     * Obtiene el nombre del producto.
     * @return Nombre del producto
     */
    public String getNombre() {
        return nombre;
    }
    
    /**
     * Establece el nombre del producto.
     * @param nombre Nombre del producto
     */
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    
    /**
     * Obtiene el precio del producto.
     * @return Precio del producto
     */
    public Double getPrecio() {
        return precio;
    }
    
    /**
     * Establece el precio del producto.
     * @param precio Precio del producto
     */
    public void setPrecio(Double precio) {
        this.precio = precio;
    }
    
    /**
     * Obtiene la fecha de alta del producto.
     * @return Fecha de alta
     */
    public Date getFechaAlta() {
        return fechaAlta;
    }
    
    /**
     * Establece la fecha de alta del producto.
     * @param fechaAlta Fecha de alta
     */
    public void setFechaAlta(Date fechaAlta) {
        this.fechaAlta = fechaAlta;
    }
    
    /**
     * Obtiene la categoría a la que pertenece el producto.
     * @return Categoría del producto
     */
    public Categoria getCategoria() {
        return categoria;
    }
    
    /**
     * Establece la categoría del producto.
     * @param categoria Categoría del producto
     */
    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }
}
