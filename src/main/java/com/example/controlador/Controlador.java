package com.example.controlador;

import java.util.ArrayList;
import java.util.List;

import com.example.model.Categoria;
import com.example.model.Producto;
import com.example.gestor.GestorCategoria;
import com.example.gestor.GestorProducto;

public class Controlador {
    Integer opcion;
    Vista vista;
    GestorCategoria gestorCategoria;
    GestorProducto gestorProducto;

    public Controlador() {
        vista = new Vista();
        gestorCategoria = new GestorCategoria();
        gestorProducto = new GestorProducto();
        opcion = 0;
    }

    public void execute() {
        Categoria categoriaTemp;
        Producto productoTemp;
        List<Categoria> categorias = gestorCategoria.getCategorias();
        vista.mostrarMenu();
        while (opcion != 4) {
            opcion = vista.leerEntero();
            switch (opcion) {
                case 1:
                    categoriaTemp = vista.crearCategoria();
                    gestorCategoria.create(categoriaTemp);
                    categorias.add(categoriaTemp);
                    break;
                case 2:
                    if (!categorias.isEmpty()) {
                        categoriaTemp = vista.seleccionarCategoria(categorias);
                        productoTemp = vista.crearProducto(categoriaTemp);
                        gestorProducto.create(productoTemp);
                        List<Producto> nuevaProductos = addProducto(productoTemp,categoriaTemp.getProductos());
                        gestorCategoria.updateLista(categoriaTemp,nuevaProductos);
                    } else {
                        vista.noHayCategorias();
                    }
                    break;
                case 3:
                    categoriaTemp = vista.seleccionarCategoria(categorias);
                    gestorCategoria.mostrarProductos();
                    break;
                default:
                    break;
            }
            vista.mostrarMenu();
        }

    }
        public List<Producto> addProducto(Producto nuevoProducto,List<Producto> productos) {
        ArrayList<Producto> nuevaProductos = new ArrayList<Producto>();
        for (Producto producto: productos) {
            nuevaProductos.add(producto);
        }
        nuevaProductos.add(nuevoProducto);
        return nuevaProductos;
    }
}
