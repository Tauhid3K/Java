/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package inheritance;

/**
 *
 * @author Tauhid
 */
public class inheritance5 {
    public static void main(String[] args) {
        
        SavingsAccount savingsAccount = new SavingsAccount(500); 
        savingsAccount.deposit(200); 
        savingsAccount.withdraw(150); 
        savingsAccount.withdraw(600); 
    }
}

class BankAccount {
    double balance;

    BankAccount(double initialBalance) {
        this.balance = initialBalance;
    }

    void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: $" + amount);
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }
}

class SavingsAccount extends BankAccount {

    SavingsAccount(double initialBalance) {
        super(initialBalance); 
    }

    void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawn: $" + amount);
        } else if (amount > balance) {
            System.out.println("Insufficient balance. Cannot withdraw $" + amount);
        } else {
            System.out.println("Invalid withdraw amount.");
        }
    }
}