package com.javatask.operationsfunc;

public class Main {
    public static void main (String[] args){
        int intNum = 1;
        long longNum = 2;
        byte byteNum = 3;
        short shortNum = 4;
        float floatNum = 5;
        double doubleNum = 6.1;

        System.out.println(sum(intNum, longNum));
        System.out.println(substraction(floatNum, byteNum));
        System.out.println(multiplication(doubleNum, shortNum));
        System.out.println(division(floatNum, longNum));
        System.out.println(mod(doubleNum, longNum));

    }

    public static long sum(int a, long b){
        return a + b;
    }

    public static float substraction(float a, byte b){
        return a - b;
    }

    public static double multiplication(double a, short b){
        return a * b;
    }

    public static float division(float a, long b){
        return a / b;
    }

    public static double mod(double a, long b){
        return a % b;
    }
}
