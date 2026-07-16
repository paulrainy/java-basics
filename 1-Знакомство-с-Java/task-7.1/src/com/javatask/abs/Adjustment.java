package com.javatask.abs;

public class Adjustment {

    private Bill bill;

    protected void setBill(Bill bill) {
        this.bill = bill;
    }

    protected void addToBill(double changeNum) {
        if ((bill.getAmount() + changeNum) <= Double.MAX_VALUE){
            bill.setAmount(bill.getAmount() + changeNum);
            System.out.println("Adjustment is succeeded, current sum: " + bill.getAmount());
        }
        else {
            System.out.println("Adjustment isn't succeeded, current sum: " + bill.getAmount());
        }
    }
}
