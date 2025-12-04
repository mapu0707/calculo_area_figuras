package com.devsenior.model;

public class Circulo extends Figura{
    private String color;

    public Circulo(String name, int area, String color) {
        super(name, area);
        this.color = color;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }
    
    @Override
    public double calculoDeArea(double radio, double b){
        double area = Math.PI * Math.pow(radio, 2);
        return area;
    }

}
