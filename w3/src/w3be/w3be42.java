/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package w3be;

/**
 *
 * @author Tauhid
 */
import java.io.Console;
public class w3be42 {
    public static void main(String[]args){
        Console console = System.console();
        if(console == null){
            System.err.println("No console available");
            return;
        }
        char[] password = console.readPassword("Enter your password: ");
        String passwordstring = new String(password);
        
        System.out.println("Your password is: "+passwordstring);
        java.util.Arrays.fill(password, '\u0000');
    }
    
}
