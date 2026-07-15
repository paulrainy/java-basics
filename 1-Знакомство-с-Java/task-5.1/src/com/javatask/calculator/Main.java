package com.javatask.calculator;

import java.util.Scanner;

public class Main {
    public static void main (String[] args){
        Scanner input = new Scanner(System.in);

        System.out.println("Input first num:");
        double firstNum = input.nextInt();

        System.out.println("Input second num:");
        double secondNum = input.nextInt();

        System.out.println("Выберете операцию: " +
                "1 - сложение, 2 - вычитание, 3 - умножение, 4 - целочисленное деление, 5 - деление с остатком");
        int mode = input.nextInt();

        switch (mode){
            case 1: {
                System.out.println(firstNum + secondNum);
                break;
            }
            case 2: {
                System.out.println(firstNum - secondNum);
                break;
            }
            case 3: {
                System.out.println(firstNum * secondNum);
                break;
            }
            case 4: {
                System.out.println((int) firstNum / (int) secondNum);
                break;
            }
            case 5: {
                System.out.println(firstNum / secondNum);
                break;
            }
            default:
                System.out.println("there is no such mode");
        }

    }
}
