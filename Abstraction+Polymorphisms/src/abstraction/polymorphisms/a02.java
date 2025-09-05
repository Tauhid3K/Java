/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package abstraction.polymorphisms;

/**
 *
 * @author Tauhid
 */
public class a02 {
    public static void main(String[] args) {
        BankA b1 = new BankA();
        BankB b2 = new BankB();
        BankC b3 = new BankC();
        
        System.out.println("BankA "+b1.getBalance());
        System.out.println("BankB "+b2.getBalance());
        System.out.println("BankC "+b3.getBalance());
    }
}

abstract class Bank{
    abstract double getBalance();
}

class BankA extends Bank{
    private double balance = 100;
    double getBalance(){
        return balance;
    }
}

class BankB extends Bank{
    private double balance = 150;
    double getBalance(){
        return balance;
    }
}

class BankC extends Bank{
   private double balance = 200;
    double getBalance(){
        return balance;
    }
}