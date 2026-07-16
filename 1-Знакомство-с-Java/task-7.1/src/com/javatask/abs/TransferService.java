package com.javatask.abs;

public class TransferService {

    public void transfer(Account sendingPerson, Account gettingPerson, double amount){
        PaymentService removeMoney = new PaymentService();
        removeMoney.makePayment(sendingPerson, amount);

        AdjustmentService addMoney = new AdjustmentService();
        addMoney.makeAdjustment(gettingPerson, amount);
    }
}
