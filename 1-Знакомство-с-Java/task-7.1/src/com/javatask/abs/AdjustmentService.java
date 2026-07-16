package com.javatask.abs;

public class AdjustmentService extends Adjustment {

    public void makeAdjustment(Account account, double amount){
        Adjustment operation = new Adjustment();
        operation.setBill(account.getBill());
        operation.addToBill(amount);
    }
}
