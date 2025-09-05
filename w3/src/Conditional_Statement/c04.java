/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Conditional_Statement;

/**
 *
 * @author Tauhid
 */
import java.util.Scanner;
public class c04 {
    public static void main(String[]args){
        Scanner in = new Scanner(System.in);
        
        System.out.print("Enter a number:");
        float n  = in.nextFloat();
        
       if(n>0)
       {
           if(n<1)
           {
               System.out.println("Positive small number");
           }else if(n>1000000)
           {
               System.out.println("Positive large number");
           }else
           {
           System.out.println("Number is positive");
           }
       }else if (n<0)
       {
            if(Math.abs(n)<1)
           {
               System.out.println("Negative small number");
           }else if(Math.abs(n)>1000000)
           {
               System.out.println("Negative large number");
           }else
           {
           System.out.println("Number is negative");
           }
       }else{
           System.out.println("Number is zero");
       }
    }
}

