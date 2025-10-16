package com.pd.solids;

public class Square implements Shape{

    private double side;

    public Square(double side){
        this.side=side;
    }

     double getSide(){
        return this.side;
    }

    @Override
    public double area() {
        double side = getSide();
        return side * side ;
    }

    @Override
    public double perimetre() {
        double side = getSide();
        return 4 * side ;
    }

}
