package com.javatask.abs;

public class Account {

    private Person person;
    private Bill bill;

    public Bill getBill() {
        return bill;
    }

    public Person getPerson() {
        return person;
    }

    public void showBillAmount(){
        System.out.println("Current " + this.person.getName() + "'s amount of bill is: " + this.bill.getAmount());
    }

    private Person createPersonForAcc(String name, String surname, String phoneNum){
        Person user = new Person();
        user.setName(name);
        user.setSurname(surname);
        user.setPhoneNumber(phoneNum);

        return user;
    }

    private Bill createBillForAcc(){
        Bill deposit = new Bill();
        deposit.setAmount(0);

        return deposit;
    }

    public void createAcc (String name, String surname, String phoneNum){
        this.person = createPersonForAcc(name, surname, phoneNum);
        this.bill = createBillForAcc();
    }
}
