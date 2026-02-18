package com.Atmconsolebasedapp;

public class IMplement implements ATMinterface {

    private double balance = 5000; 

    public static void main(String[] args) {

        
    }

    @Override
    public void checkBalance() {
        System.out.println("Your balance is: " + balance);
    }

    @Override
    public void deposit(double amount) {
        balance += amount;
        System.out.println("Deposited: " + amount);
        checkBalance();
    }

    @Override
    public void withdraw(double amount) {
        if (amount < balance) {
            System.out.println("Insufficient balance!");
        } else {
            balance -= amount;
            System.out.println("Withdrawn: " + amount);
        }
        checkBalance();
    }
}
