package com.pd.solids;

public class Cube implements Shape,ThreeDimensionalShapes{


    private double side;

    public Cube(double side ){
        this.side=side;
    }

    public double getSide(){
        return this.side;
    }
    @Override
    public double area() {
        return 6 * side * side;
    }

    @Override
    public double perimetre() {
        return 12 * side ;
    }

    @Override
    public double volume() {
        return Math.pow(side,3);
    }
}
