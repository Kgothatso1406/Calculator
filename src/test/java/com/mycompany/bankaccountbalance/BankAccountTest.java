/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/UnitTests/JUnit5TestClass.java to edit this template
 */
package com.mycompany.bankaccountbalance;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;


/**
 *
 * @author user
 */

    //test for bankAccount class
public class BankAccountTest {
 
    //test if deposit add money correctly
    @Test
    public void testDeposit(){
        BankAccount acc = new BankAccount();
        acc.setBalance(500.00);
        
        double newBalance = acc.deposit(250.00);
        
        assertEquals(750.00 , newBalance,0.01);
        
    }
    //test getters and setters for account number
    @Test
    public void testSetAndGetAccountNumber(){
        BankAccount acc = new BankAccount();
        acc.setAccountNumber("62123456789");
        
        assertEquals("62123456789" , acc.getAccountNumber());
    }
    //test getters and setters for holder name 
    @Test
    public void testSetAndGetHolderName(){
        BankAccount acc = new BankAccount();
        acc.setHolderName("Kgothatso");
        
        assertEquals("Kgothatso", acc.getHolderName());
    }
    
}
    
   