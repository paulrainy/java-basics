package com.javatask.abs;

public class Main {

    public static void main (String[] args){
        Account userPaul = new Account();
        Account userLev = new Account();

        userPaul.createAcc("Paul", "Rainy", "1234");
        userLev.createAcc("Lev", "Elysium", "5678");

        userPaul.showBillAmount();
        userLev.showBillAmount();

        AdjustmentService startMoney = new AdjustmentService();
        startMoney.makeAdjustment(userPaul, 1000);

        userPaul.showBillAmount();

        PaymentService buySocks = new PaymentService();
        buySocks.makePayment(userPaul, 100);

        userPaul.showBillAmount();

        TransferService transfer = new TransferService();
        transfer.transfer(userPaul, userLev, 200);

        userPaul.showBillAmount();
        userLev.showBillAmount();
    }
}
