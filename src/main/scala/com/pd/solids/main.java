package com.pd.solids;

import java.util.Arrays;
import java.util.List;

 class Main {

    public static void main (String[] args) {
        IAreaCalculator ac = new AreaCalculator();
        Square square = new Square(5);
        Circle circle = new Circle(5);
        Cube cube = new Cube (1);
        List<Shape> shapes = Arrays.asList(circle,square,cube);
        double combinedSum = ac.calculateCombinedArea(shapes);
        System.out.println(combinedSum);

    }

}
