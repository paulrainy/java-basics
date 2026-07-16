package com.javatask.abs;

public class Payment {

    private Bill bill;

    protected void setBill(Bill bill) {
        this.bill = bill;
    }

    protected void subtractFromBill(double changeNum) {
        if ((bill.getAmount() - changeNum) >= 0){
            bill.setAmount(bill.getAmount() - changeNum);
            System.out.println("Payment is succeeded, current sum: " + bill.getAmount());
        }
        else {
            System.out.println("Payment isn't succeed, current sum: " + bill.getAmount());
        }
    }
}
