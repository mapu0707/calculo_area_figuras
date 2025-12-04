package com.devsenior.model;

public class Figura {
    private String name;
    private double area;
    
    public Figura(String name, int area) {
        this.name = name;
        this.area = area;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getArea() {
        return area;
    }

    public void setArea(int area) {
        this.area = area;
    }

    public double calculoDeArea(double a, double b){
        area = a*b;
        return area;

    }
    
}
