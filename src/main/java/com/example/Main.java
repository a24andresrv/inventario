package com.example;

import com.example.controlador.Controlador;
import com.example.util.HibernateUtil;

public class Main {
    public static void main(String[] args) {
        Controlador controlador = new Controlador();
        controlador.execute();
        HibernateUtil.close();
    }
}