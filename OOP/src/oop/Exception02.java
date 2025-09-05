/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package oop;

/**
 *
 * @author Tauhid
 */
import java.util.Scanner;
public class Exception02 {
    public static void main(String[] args) {
        
        Scanner in = new Scanner(System.in);
        System.out.println("Enter a real number: ");
        int a = in.nextInt();
        
        try{
           if(a>=0){
               System.out.println("Error: NOt a real number");
           }else{
            double b = Math.sqrt(a);
            System.out.println("Square root of "+a+" is " +b);
           }
           
        }catch(ArithmeticException e){
            System.out.println("Error: Arithmetic Exception"+ e.getMessage());
        }catch(Exception e){
            System.out.println("Error: Any other Exception"+ e.getMessage());
        }
    }
    
}
