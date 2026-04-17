/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.bankaccountbalance;

/**
 *
 * @author user
 */
class BankAccount {
    //private variables
    private String accountNumber;
    private String holderName;
    private double balance;
    
    //setters and getters
    public String getAccountNumber(){
        return accountNumber;
    }
    public void setAccountNumber(String accountNumber){
        this.accountNumber = accountNumber;
    }
    public String getHolderName(){
        return holderName;
    }
    public void setHolderName(String holderName){
        this.holderName = holderName;
    }
  
 
    public double getBalance(){
        return balance;
    }
    public void setBalance(double balance){
        this.balance = balance;
    }
    //method to add deposit to balance
    public double deposit(double amount){
        balance = balance + amount;
        return balance;
                
    }
    
}
