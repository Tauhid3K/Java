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
public class w3be6 {
    public static void main(String[]args){
        System.out.print("Enter a number: ");
        
        Scanner in = new Scanner(System.in);
        int n1 = in.nextInt();
        
        System.out.print("Enter another number: ");
        int n2 = in.nextInt();
        
        System.out.println(n1+"+"+n2+"="+(n1+n2));
        System.out.println(n1+"-"+n2+"="+(n1-n2));
        System.out.println(n1+"X"+n2+"="+(n1*n2));
        System.out.println(n1+"/"+n2+"="+(n1/n2));
        System.out.println(n1+"%"+n2+"="+(n1%n2));
        
    }
    
}
