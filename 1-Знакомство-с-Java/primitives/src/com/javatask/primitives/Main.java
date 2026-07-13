package com.javatask.primitives;

public class Main {
    public static void main (String[] args){
        int intType = Integer.MAX_VALUE;
        long longType = Long.MAX_VALUE;
        byte byteType = Byte.MAX_VALUE;
        short shortType = Short.MAX_VALUE;
        char charType = Character.MAX_VALUE;
        boolean booleanType = true;
        float floatType = Float.MAX_VALUE;
        double doubleType = Double.MAX_VALUE;

        System.out.println(intType);
        System.out.println(longType);
        System.out.println(byteType);
        System.out.println(shortType);
        System.out.println(((int) charType));
        System.out.println(booleanType);
        System.out.println(floatType);
        System.out.println(doubleType);

    }
}
