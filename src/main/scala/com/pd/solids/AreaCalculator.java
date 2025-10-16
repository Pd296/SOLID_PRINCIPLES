package com.pd.solids;

import java.util.List;

public class AreaCalculator implements IAreaCalculator {

    private double sum =0 ;
    @Override
    public  double calculateCombinedArea(List<Shape> shapes){

        for(Shape shape:shapes){
            sum += shape.area();
        }

     return sum;
    }
}
