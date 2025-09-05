/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Conditional_Statement;

import java.util.Scanner;
public class c05 {
    public static void main(String[]args){
        Scanner in = new Scanner(System.in);
        
        System.out.print("Input a number (1-7)");
        int n = in.nextInt();
        
        if (n<1 || n>7)
        {
            System.out.print("Please enter a number between (1-7): ");
        }else
        {
            switch(n){
                    case 1:
                    System.out.println("Saturday");
                    break;
                    case 2:
                    System.out.println("Sunday");
                    break;
                    case 3:
                    System.out.println("Monday");
                    break;
                    case 4:
                    System.out.println("Tuesday");
                    break;
                    case 5:
                    System.out.println("Wednesday");
                    break;
                    case 6:
                    System.out.println("Thursday");
                    break;
                    case 7:
                    System.out.println("Friday");
                    break;
                    default: 
                        System.out.println("Invalid number");
                    break;
            }
        }
    }
}
