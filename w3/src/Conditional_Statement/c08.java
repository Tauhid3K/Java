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
public class c08 {
    public static void main(String[]args)
    {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter a single character from alphabet: ");
        String str = in.next();
        int length = str.length();
        
        if(length == 1 && str.matches("[a-zA-Z]+"))
        {
            
            if(str == "a" || str == "e" ||str == "i" ||str == "o" ||str == "u" || str == "A" ||str == "E" ||str == "I" ||str == "O" || str == "U")
                System.out.println(str+" is a vowel");
            else
                System.out.println(str+" is a Consonent");
        }else
            System.out.println(str+" is not valid");
    }
    
}