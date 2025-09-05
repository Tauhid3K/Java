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
public class c07 {
    public static void main(String[]args)
    {
        Scanner in = new Scanner(System.in);
        
        System.out.print("Enter the number of the month: ");
        int a = in.nextInt();
        
        System.out.print("Enter the year: ");
        int b = in.nextInt();
        
        if(a<=12 && a>0)
        {
            if(a == 2)
            {
                if(b%4 == 0|| b%400 == 0)
                    System.out.println("The year "+b+" has 29 days");
                else
                    System.out.println("The year "+b+" has 28 days");
            }else if(a == 1 || a == 3 || a == 5 ||a == 7 ||a == 8 ||a == 10 ||a == 12)
                System.out.println("The year "+b+" has 31 days");
            else
                System.out.println("The year "+b+" has 30 days");
        }else{
            System.out.println("Invalid input");
        }
    }
}
