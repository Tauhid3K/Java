/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package w3be;

/**
 *
 * @author Tauhid
 */
import java.util.Scanner;
public class w3be37 {
    public static void main(String[]args){
        Scanner in = new Scanner(System.in);
        System.out.print("Tnput a string: ");
        String instring = in.nextLine();
        
        StringBuilder reversedString = new StringBuilder(instring);
        reversedString.reverse();
        
        System.out.println("Reversed string: " + reversedString);
    }
    
}
