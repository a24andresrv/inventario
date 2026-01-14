package com.example.controlador;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Scanner;

import com.example.model.Categoria;
import com.example.model.Producto;

public class Vista {
    Scanner sc = new Scanner(System.in);

    public Categoria crearCategoria() {
        System.out.println("Introduce el nombre de la categoria: ");
        String nombre = sc.nextLine();
        System.out.println("Introduce una descripción: ");
        String descripcion = sc.nextLine();
        List<Producto> productos = new ArrayList<Producto>();
        Categoria categoria = new Categoria(nombre,descripcion,productos);
        return categoria;
    }

    public Categoria seleccionarCategoria(List<Categoria> categorias) {
        System.out.println("Selecciona una categoría");
        for (int i = 0; i < categorias.size(); i++) {
            System.out.println((i + 1) + ". " + categorias.get(i).getNombre());
        }
        Integer seleccion = leerEntero();
        Categoria categoria = categorias.get(seleccion - 1);
        return categoria;
    }

    public Producto crearProducto(Categoria categoria) {
        System.out.println("Escriba el nombre del producto");
        String nombre = sc.nextLine();
        System.out.println("Escriba el precio del producto");
        Double precio = leerDecimal();
        return new Producto(nombre,precio);
    }

    public void noHayCategorias() {
        System.out.println("No hay categorias disponibles");
    }

    public void mostrarMenu() {
        System.out.println("Gestion de inventario");
        System.out.println("1. Nueva categoria");
        System.out.println("2. Nuevo producto");
        System.out.println("3. Listar productos por categoría");
        System.out.println("4. Salir");
    }

    public Integer leerEntero() {
        Integer entero = null;
        while (entero == null) {
            try {
                entero = Integer.parseInt(sc.nextLine());
            } catch (Exception e) {
                System.out.println("Error leyendo el numero, introduzca un entero: " + e.getMessage());
            }
        }
        return entero;
    }

    public Double leerDecimal() {
        Double decimal = null;
        while (decimal == null) {
            try {
                decimal = Double.parseDouble(sc.nextLine());
            } catch (Exception e) {
                System.out.println("Error leyendo, el numero introduzca un decimal: " + e.getMessage());
            }
        }
        return decimal;
    }
}
