package com.pd.solids;

public class Circle implements Shape{

    private double radius;

    public Circle(double radius) {this.radius=radius;}
    private double getRadius(){return radius;}

    @Override
    public double area() {

      return Math.PI * radius * radius ;
    }

    @Override
    public double perimetre() {
        return Math.PI * 2 * radius;
    }

}
