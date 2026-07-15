package com.javatask.firsttask;

import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main (String[] args){
        int[] arr = firstTask();

        secondTask(arr);

    }

    public static int[] firstTask(){
        Scanner input = new Scanner(System.in);

        // Нужно считать с консоли число
        System.out.println("Input the size of array");
        int arrSize = input.nextInt();

        // создать целочисленный массив размером введенного числа
        int[] arr = new int[arrSize];
        // заполнить его (с помощью класса Random)
        int[] newArr = randomArrFill(arr);

        printArray(newArr);

        System.out.println("Input target num");
        int targetNum = input.nextInt();

        boolean negativeCondition = true;
        for (int i : newArr){
            if (i == targetNum){
                System.out.println("The number was found!");
                negativeCondition = false;
                break;
            }
        }
        if (negativeCondition){
            System.out.println("The number wasn't found!");
        }

        return newArr;
    }

    public static void secondTask(int[] arr){
        int maxNum = 0;
        for (int i : arr){
            if (i > maxNum){
                maxNum = i;
            }
        }

        System.out.println("Max num is: " + maxNum);
    }

    public static int[] randomArrFill (int[] arrayToFill){
        Random rnd = new Random();
        for (int i = 0; i < arrayToFill.length; i++){
            arrayToFill[i] = rnd.nextInt(1, 9);
        }

        return arrayToFill;
    }

    public static void printArray (int[] arr){
        System.out.println("Generated array");
        for (int i : arr){
            System.out.println(i);
        }
    }
}
