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
public class c03 {
    public static void main(String[]args){
        Scanner in = new Scanner(System.in);
        
        System.out.print("Input the first number:");
        int a = in.nextInt();
        
        System.out.print("Input the second number:");
        int b = in.nextInt();
        
        System.out.print("Input the third number:");
        int c = in.nextInt();
        
        if (a > b && a > c) {
            System.out.println("The greatest number is: " + a);
        } else if (b > a && b > c) {
            System.out.println("The greatest number is: " + b);
        } else {
            System.out.println("The greatest number is: " + c);
        }
    }
}
