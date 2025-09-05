/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Exception;

/**
 *
 * @author Tauhid
 */
import java.util.Scanner;

public class e02 {
    public static void main(String[] args) {
        System.out.println("Enter a real number: ");
        Scanner in = new Scanner(System.in);
        double a = in.nextInt();
        try{
            if(a>0){
            double root = Math.sqrt(a);
                System.out.println("Root "+root);
        }else{
            System.out.println("Cannot compute the square root of a negative number. ");
        } 
        }catch(NumberFormatException e){
            System.out.println("Invalid input. Please enter a valid real number");
        }
        finally {
            in.close();
        }
    }
}