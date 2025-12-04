package com.devsenior.model;

public class Rectangulo extends Figura{
    private String color;
    private double largo;
    private double ancho;
    private double area;

    public Rectangulo(String name, String color, double largo, double ancho) {
        super(name);
        this.color = color;
        this.largo = largo;
        this.ancho = ancho;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public double getLargo() {
        return largo;
    }

    public void setLargo(double largo) {
        this.largo = largo;
    }

    public double getAncho() {
        return ancho;
    }

    public void setAncho(double ancho) {
        this.ancho = ancho;
    }

    @Override
    public void calculoDeArea(){
        area = largo * ancho;
        System.out.println("El area del rectangulo es: " +area);
    }
    public void mostrarDatos(){
        System.out.println(getName()+ " | el area es:" + area + " Color: " +color);
    }
}
