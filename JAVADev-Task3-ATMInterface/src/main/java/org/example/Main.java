package org.example;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        Bank bank = new Bank();

        Account account1 = new Account(1245, "user_01", 5000);
        bank.addAccount(account1);

        Account account2 = new Account(9824, "user_02", 4560);
        bank.addAccount(account2);

        System.out.println("Starting ATM System...");
        ATM atm = new ATM();
        atm.start(bank);
    }
}