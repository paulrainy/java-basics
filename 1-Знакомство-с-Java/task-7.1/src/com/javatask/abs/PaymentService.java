package com.javatask.abs;

public class PaymentService extends Payment{

    public void makePayment(Account account, double amount){
        Payment operation = new Payment();
        operation.setBill(account.getBill());
        operation.subtractFromBill(amount);
    }
}
