package org.example;

public class Calculator {

    public double divide(double numerator, double denominator){
        if(denominator == 0){throw new ArithmeticException();}
        return numerator / denominator;
    }

    public double divide(double numerator, double denominator, int rounding){
        if(denominator == 0){throw new ArithmeticException();}
        double scale = Math.pow(10, rounding);
        return Math.round((numerator / denominator) * scale) / scale;
    }

}
