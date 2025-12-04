package com.devsenior.service;


import com.devsenior.model.Circulo;
import com.devsenior.model.Rectangulo;

public class CalculadorService {
    public static void start() {
        Rectangulo fig1 = new Rectangulo("Rectangulo", "Rojo", 2, 4);
        Circulo fig2 = new Circulo("Circulo", "Verde", 3);

        fig1.calculoDeArea();
        fig2.calculoDeArea();   
        fig1.mostrarDatos();
        fig2.mostrarDatos(); 
    }
}
