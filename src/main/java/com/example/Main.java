package com.example;

import com.example.controlador.Controlador;
import com.example.util.HibernateUtil;

/**
 * Clase principal que inicia la aplicación de gestión de inventario.
 * 
 * @author Andrés
 * @version 1.0
 */
public class Main {
    /**
     * Método principal que ejecuta la aplicación.
     * Inicializa el controlador, ejecuta el menú principal y cierra la conexión con Hibernate.
     * 
     * @param args Argumentos de línea de comandos (no utilizados)
     */
    public static void main(String[] args) {
        // Crear una instancia del controlador
        Controlador controlador = new Controlador();
        
        // Ejecutar el bucle principal del programa
        controlador.execute();
        
        // Cerrar el EntityManagerFactory al finalizar
        HibernateUtil.close();
    }
}