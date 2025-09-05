/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package oop;

/**
 *
 * @author Tauhid
 */
public class Exception01 {
    public static void main(String[]args){
    try {
    class CatchExercise{
        int[] a = new int[5];
    }
    
    CatchExercise exercise = new CatchExercise();
    exercise.a[5] = 30/5;
      
    }catch(ArithmeticException e){
        System.out.println("Error: Arithmetic exception occurred - " + e.getMessage());
    }catch( ArrayIndexOutOfBoundsException e){
        System.out.println("Error: Array index out of bounds exception occurred - " + e.getMessage());
    }
        
    }
}
