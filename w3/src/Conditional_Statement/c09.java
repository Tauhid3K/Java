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
public class c09 {
    public static void main(String[]args){
        Scanner in = new Scanner(System.in);
        System.out.println("Enter the year: ");
        int b  = in.nextInt();
        
        if(b%4 == 0|| b%400 == 0)
            System.out.println("The year "+b+" is a leap year");
        else
            System.out.println("The year "+b+" is not leap year");
    
    }
}
