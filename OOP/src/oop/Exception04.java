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
public class Exception04 {
     public static void main(String[] args) {
      Scanner in = new Scanner(System.in);
        System.out.println("Enter a real number: ");
        int a = in.nextInt();
        
        
        try{
           checkOdd(a);           
        }catch(IllegalArgumentException e){
            System.out.println("Error: Arithmetic Exception"+ e.getMessage());
        }catch(Exception e){
            System.out.println("Error: Any other Exception"+ e.getMessage());
        }
    }
     
     public static void checkOdd(int a){
         if( a%2 !=0 )
             throw new IllegalArgumentException("Odd number");
     }
}


