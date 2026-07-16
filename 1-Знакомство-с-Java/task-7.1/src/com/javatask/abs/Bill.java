package com.javatask.abs;

public class Bill {

    private double amount;

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        if (amount < 0 || amount > Double.MAX_VALUE){
            System.out.println("Amount of bill can't be lower than 0 or bigger than Double.MAX_VALUE");
        }
        else {
            this.amount = amount;
            System.out.println("The amount of bill is successfully set: " + this.amount);
        }
    }
}
