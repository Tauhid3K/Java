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
public class w3be38 {
    public static void main(String[]args){
       Scanner in = new Scanner(System.in);
       System.out.print("Enter a string: ");
       String s =in.nextLine();
       
       int letterCount = 0;
       int spaceCount = 0;
       int numberCount = 0;
       int otherCount = 0;
       
       for(char c : s.toCharArray()){
           if(Character.isLetter(c)){
               letterCount++;
           }else if(Character.isSpaceChar(c)){
               spaceCount++;
           }else if(Character.isDigit(c)){
           numberCount++;
           }else {
               otherCount++;
           }
       }
        System.out.println("The string is :  " + s);
        System.out.println("letter: " + letterCount);
        System.out.println("space: " + spaceCount);
        System.out.println("number: " + numberCount);
        System.out.println("other: " + otherCount);

    }
    
}
