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
public class Exception03 {
    public static void main(String[] args) {
        
        Scanner in = new Scanner(System.in);
        
        int i = in.nextInt();
        int j = in.nextInt();
        
        int result = i/j;
               
        
        try{
            if(j==0){
               throw new ArithmeticException("Intentional exception: Division by zero.");
            }           
        }catch(ArithmeticException e){
            System.out.println("Error: Arithmetic exception"+e.getMessage());    
        }catch(Exception e){
            System.out.println("Error: Other Exceptions"+e.getMessage());
        }
    }
}
