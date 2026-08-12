package org.example;

public class Transaction {

    private String type;
    private int amount;
    private int balance;

    public Transaction(String type, int amount, int balance) {
        this.type = type;
        this.amount = amount;
        this.balance = balance;
    }

    public String printHistory(){
        return type+": Rs" + amount + ". Your balance is: "+ balance;
    }
}
