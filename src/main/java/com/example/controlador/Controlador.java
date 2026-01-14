package com.example.controlador;

import java.util.ArrayList;
import java.util.List;

import com.example.model.Categoria;
import com.example.model.Producto;
import com.example.gestor.GestorCategoria;
import com.example.gestor.GestorProducto;

/**
 * Controlador principal de la aplicación de gestión de inventario.
 * Coordina la interacción entre la vista y los gestores de datos.
 * 
 * @author Andrés
 * @version 1.0
 */
public class Controlador {
    /** Opción seleccionada por el usuario en el menú */
    Integer opcion;
    
    /** Objeto Vista para la interacción con el usuario */
    Vista vista;
    
    /** Gestor de operaciones CRUD para categorías */
    GestorCategoria gestorCategoria;
    
    /** Gestor de operaciones CRUD para productos */
    GestorProducto gestorProducto;

    /**
     * Constructor que inicializa todos los componentes del controlador.
     */
    public Controlador() {
        vista = new Vista();
        gestorCategoria = new GestorCategoria();
        gestorProducto = new GestorProducto();
        opcion = 0;
    }

    /**
     * Método principal que ejecuta el bucle del menú de la aplicación.
     * Gestiona las opciones seleccionadas por el usuario:
     * 1. Nueva categoría
     * 2. Nuevo producto
     * 3. Listar productos por categoría
     * 4. Salir
     */
    public void execute() {
        Categoria categoriaTemp;
        Producto productoTemp;
        
        // Cargar todas las categorías existentes desde la BD
        List<Categoria> categorias = gestorCategoria.getCategorias();
        
        vista.mostrarMenu();
        while (opcion != 4) {
            opcion = vista.leerEntero();
            switch (opcion) {
                case 1:
                    // Crear nueva categoría
                    categoriaTemp = vista.crearCategoria();
                    gestorCategoria.create(categoriaTemp);
                    categorias.add(categoriaTemp);
                    break;
                case 2:
                    // Crear nuevo producto asociado a una categoría
                    if (!categorias.isEmpty()) {
                        categoriaTemp = vista.seleccionarCategoria(categorias);
                        productoTemp = vista.crearProducto(categoriaTemp);
                        productoTemp.setCategoria(categoriaTemp);  // Establecer la relación bidireccional
                        gestorProducto.create(productoTemp);
                    } else {
                        vista.noHayCategorias();
                    }
                    break;
                case 3:
                    // Listar productos por categoría (pendiente de implementar)
                    categoriaTemp = vista.seleccionarCategoria(categorias);
                    gestorCategoria.mostrarProductos();
                    break;
                default:
                    break;
            }
            vista.mostrarMenu();
        }

    }
    
    /**
     * Método auxiliar para agregar un producto a una lista existente.
     * 
     * @param nuevoProducto Producto a agregar
     * @param productos Lista de productos existente
     * @return Nueva lista con el producto añadido
     */
    public List<Producto> addProducto(Producto nuevoProducto, List<Producto> productos) {
        ArrayList<Producto> nuevaProductos = new ArrayList<Producto>();
        for (Producto producto : productos) {
            nuevaProductos.add(producto);
        }
        nuevaProductos.add(nuevoProducto);
        return nuevaProductos;
    }
}
