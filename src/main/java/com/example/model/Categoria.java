package com.example.model;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.*;

@Entity 
public class Categoria {
    public Categoria(){}
    public Categoria(String nombre,String descripcion, List<Producto> productos) {
        this.nombre=nombre;
        this.descripcion=descripcion;
        this.productos=productos;
    }
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String nombre;
    private String descripcion;
    @OneToMany(targetEntity = Producto.class)
    private List<Producto> productos= new ArrayList<>();
    public Integer getId() {
        return id;
    }
    public void setId(Integer id) {
        this.id = id;
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public String getDescripcion() {
        return descripcion;
    }
    public void setDescripcion(String descripicion) {
        this.descripcion = descripicion;
    }
    public List<Producto> getProductos() {
        return productos;
    }
    public void setProductos(List<Producto> productos) {
        this.productos = productos;
    }



    
}
