package org.example;

import java.util.ArrayList;
public class Account {

    private int PIN;
    private String userID;
    private int balance;
    private ArrayList<Transaction> transactionHistory;


    public Account(int PIN, String userID, int balance) {
        this.PIN = PIN;
        this.userID = userID;
        this.balance = balance;
        this.transactionHistory = new ArrayList<>();
    }

    public int getPIN() {
        return PIN;
    }

    public void setPIN(int PIN) {
        this.PIN = PIN;
    }

    public String getUserID() {
        return userID;
    }


    public int getBalance() {
        return balance;
    }

    public ArrayList<Transaction> getTransactionHistory() {
        return transactionHistory;
    }


    public boolean deposit(int amount){
        if(0<amount){
            balance += amount;
            transactionHistory.add(new Transaction("Deposit", amount, balance));
            return true;
        }
        return false;
    }

    public boolean withdraw(int amount){
        if(balance>=amount && amount>0){
            balance -= amount;
            transactionHistory.add(new Transaction("Withdrawl", amount, balance));
            return true;
        }
       return false;
    }

}
