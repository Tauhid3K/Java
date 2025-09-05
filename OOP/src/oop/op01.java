/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package oop;

import java.util.Scanner;

/**
 *
 * @author Tauhid
 */
public class op01 {
     public static void main(String[]args){
        Scanner in = new Scanner(System.in);
        
        Account myAccount = new Account();
        
        System.out.printf("Initial name is: %s%n%n", myAccount.getName());
        
        System.out.println("Please enter the name ");
        String theName = in.nextLine();
        myAccount.setName(theName);
        System.out.println();
        
        System.out.printf("Name in object myAccount is: %n%s%n", myAccount.getName());
        
    }
}

class Account
{    
    private String  name;
    
    public void setName(String name)
    {
        this.name = name;
    }
    
    public String getName()
    {
        return name;
    }
}
