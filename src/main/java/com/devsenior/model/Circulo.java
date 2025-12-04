package com.devsenior.model;

public class Circulo extends Figura{
    private String color;
    private double radio;

    
    public Circulo(String name, String color, double radio) {
        super(name);
        this.color = color;
        this.radio = radio;

    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public double getRadio() {
        return radio;
    }

    public void setRdio(double radio) {
        this.radio = radio;
    }

    @Override
    public void calculoDeArea(){
        double area = Math.PI * Math.pow(radio, 2);
        System.out.println("El area del circulo es: " +area);
    }

}
