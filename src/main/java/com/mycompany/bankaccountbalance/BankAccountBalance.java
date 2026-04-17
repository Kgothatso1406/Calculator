/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.bankaccountbalance;

import java.util.Scanner;

/**
 *
 * @author user
 */
public class BankAccountBalance {

    public static void main(String[] args) {
        
        //Scanner object to allow user input
        Scanner input = new Scanner(System.in);
        //creating an object
        BankAccount bankaccount = new BankAccount();
        
        //Declaring variables
        String accountNumber;
        String holderName;
        double initialBalance;
        double depositAmount;
        
        //Get account details from user
        System.out.print("Enter account number: ");
        accountNumber = input.nextLine();
         bankaccount.setAccountNumber(accountNumber);
        
         System.out.print("Enter account holder name: ");
        holderName = input.nextLine();
        bankaccount.setHolderName(holderName);
        
         System.out.print("Enter initial balance: ");
       initialBalance = input.nextDouble();
     
        
         System.out.print("Enter deposit amount: ");
        depositAmount = input.nextDouble();
        
        //calculating new balance
        double newBalance = bankaccount.deposit(depositAmount);
        
        //output
         System.out.println("\n--- Account Details --- ");
         System.out.println("Account Number: " + bankaccount.getAccountNumber());
         System.out.println("Account Holder: " + bankaccount.getHolderName());
         System.out.println("Updated Balance: " + newBalance);
         
         input.close();

        
    }
}
