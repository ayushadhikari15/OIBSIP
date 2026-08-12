package org.example;

import java.util.ArrayList;

public class Bank {

    private ArrayList<Account> accounts;

    public Bank() {
        this.accounts = new ArrayList<>();
    }


    public void addAccount(Account acc){
        accounts.add(acc);
    }

    public Account authenticate(String userID, int pin){
        for(Account i: accounts){
            if(i.getUserID().equals(userID) && i.getPIN()==pin){
                return i;
            }
        }
        return null;
    }

    public Account findAccount(String userId){
        for(Account acc : accounts){
            if(acc.getUserID().equals(userId)) return acc;
        }

        return null;
    }



}
