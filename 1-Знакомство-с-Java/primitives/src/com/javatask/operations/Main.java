package com.javatask.operations;

public class Main {
    public static void main (String[] args){
        int intNum = 1;
        long longNum = 2;
        byte byteNum = 3;
        short shortNum = 4;
        float floatNum = 5;
        double doubleNum = 6.1;

        long sum = intNum + longNum;
        float subtraction = floatNum - byteNum;
        double multiplication = doubleNum * shortNum;
        float division = floatNum / longNum;
        double mod = doubleNum % longNum;

        System.out.println(sum);
        System.out.println(subtraction);
        System.out.println(multiplication);
        System.out.println(division);
        System.out.println(mod);
    }
}
