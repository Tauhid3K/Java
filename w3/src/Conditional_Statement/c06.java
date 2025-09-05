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
public class c06 {
    public static void main(String[]args)
    {
       Scanner in = new Scanner(System.in);
       System.out.print("Input a floating number upto 3 decimal: ");
       float a = in.nextFloat();
       
       System.out.print("Input another floating number upto 3 decimal: ");
       float b = in.nextFloat();
       
       if(a == b)
           System.out.println("They are same");
       else 
           System.out.println("They are different.");
       
    }
}
