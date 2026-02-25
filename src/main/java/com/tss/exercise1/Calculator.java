package com.tss.exercise1;

public class Calculator {

    private Calculator(){}

    private static class Instantiator{
        private static final Calculator instance = new Calculator();
    }

    public static Calculator getInstance(){
        return Instantiator.instance;
    }

    public boolean checkDivisibility(double a , double b){
        return b != 0;
    }

    public double addition(double a, double b){
        return a + b;
    }

    public double subtraction(double a, double b){
        return a - b;
    }

    public double multiply(double a, double b){
        return a * b;
    }

    public double divide(double a, double b){
        if(b == 0) throw new ArithmeticException("Division by Zero");
        return a / b;
    }
}
