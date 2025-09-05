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
public class c01 {
    public static void main(String[]args){
        Scanner in = new Scanner(System.in);
        
        System.out.print("Enter a number:");
        int n  = in.nextInt();
       if(n>0)
       {
           System.out.println("Number is positive");
       }else if (n<0)
       {
           System.out.println("Number is negative");
       }else{
           System.out.println("Number is zero");
       }
    }
}
