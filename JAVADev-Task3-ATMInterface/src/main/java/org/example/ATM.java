package org.example;


import java.util.ArrayList;
import java.util.Scanner;


public class ATM {

    public void start(Bank bank){
        int attempts = 3;
        Scanner sc = new Scanner(System.in);
        Account currAccount = null;

        while(attempts!=0){
            System.out.println("Enter User ID: ");
            String userId = sc.next();

            System.out.println("Enter PIN: ");
            int pinId = sc.nextInt();

            currAccount = bank.authenticate(userId, pinId);

            if(currAccount != null){
                System.out.println("Login Successful! Welcome " + currAccount.getUserID());
                break;
            }else{
                attempts--;
                System.out.println("Invalid ID or PIN. Attempts left: " + attempts);
            }

            sc.nextLine();
        }

        if(currAccount==null){
            System.out.println("Account Locked. Maximum attempts reached. Exiting...");
            return;
        }

        boolean isRunning = true;

        while(isRunning){
            System.out.println("\n--- MAIN MENU ---");
            System.out.println("1. Transaction History");
            System.out.println("2. Withdraw");
            System.out.println("3. Deposit");
            System.out.println("4. Transfer");
            System.out.println("5. Quit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            switch(choice){
                case 1:
                    System.out.println("--- Transaction History ---");
                    ArrayList<Transaction> history = currAccount.getTransactionHistory();

                    if(history.isEmpty()){
                        System.out.println("No transactions yet.");
                    }else{
                        for(Transaction t : history){
                            System.out.println(t.printHistory());
                        }
                    }

                   break;

                case 2:
                    System.out.print("Enter amount to withdraw: ");
                    int amountToWithdraw = sc.nextInt();
                    boolean successWithdraw = currAccount.withdraw(amountToWithdraw);

                    if(successWithdraw){
                        System.out.println("Please collect your cash!");
                    } else {
                        System.out.println("Transaction Failed! Insufficient funds or invalid amount.");
                    }
                    break;

                case 3:
                    System.out.print("Enter amount to deposit: ");
                    int amountToDeposit = sc.nextInt();
                    boolean successDeposit = currAccount.deposit(amountToDeposit);

                    if(successDeposit){
                        System.out.println("Amount deposited");
                    }else{
                        System.out.println("Amount not deposited.");
                    }
                    break;

                case 4:
                    System.out.print("Enter Receiver's User ID: ");
                    String receiverID = sc.next();

                    System.out.print("Enter amount to transfer: ");
                    int transferAmount = sc.nextInt();
                    sc.nextLine();

                    if(receiverID.equals(currAccount.getUserID())){
                        System.out.println("Error: You cannot transfer money to your own account.");
                        break;
                    }

                    Account receiverAccount = bank.findAccount(receiverID);

                    if(receiverAccount != null) {
                        boolean isWithdrawn = currAccount.withdraw(transferAmount);

                        if(isWithdrawn){
                            receiverAccount.deposit(transferAmount);
                            System.out.println("Transfer of Rs. " + transferAmount + " to " + receiverID + " was successful!");
                        } else {
                            System.out.println("Transfer failed! Insufficient balance.");
                        }
                    } else {
                        System.out.println("Transfer failed! Receiver account not found.");
                    }

                    break;

                case 5:
                    System.out.println("Thank you for using the ATM. Goodbye!");
                    isRunning = false;
                    break;

                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }

    }

}
