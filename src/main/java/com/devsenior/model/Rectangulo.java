package com.devsenior.model;

public class Rectangulo extends Figura{
    private String color;

    public Rectangulo(String name, int area, String color) {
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
    public double calculoDeArea(double a, double b){
        double area = a*b;
        return area;
    }
}
