package com.javatask.abs;

public class Person {

    private String name;
    private String surname;
    private String phoneNumber;

    public String getName(){
        return name;
    }

    public String getSurname(){
        return surname;
    }

    public String getPhoneNumber(){
        return phoneNumber;
    }

    public void setName(String name) {
        if  (name.isEmpty()){
            System.out.println("Name cant be empty");
        }
        else {
            this.name = name;
            System.out.println("Person name is set: " + this.name);
        }
    }

    public void setSurname(String surname) {
        if  (surname.isEmpty()){
            System.out.println("Surname cant be empty");
        }
        else {
            this.surname = surname;
            System.out.println("Person surname is set: " + this.surname);
        }
    }

    public void setPhoneNumber(String phoneNumber) {
        if (phoneNumber.isEmpty()){
            System.out.println("Phone number cant be empty");
        }
        else {
            this.phoneNumber = phoneNumber;
            System.out.println("Person phone number is set: " + this.phoneNumber);
        }
    }
}
