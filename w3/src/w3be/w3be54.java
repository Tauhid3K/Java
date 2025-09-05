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
public class w3be54 {
    public static void main(String[]args){
        Scanner in = new Scanner(System.in);
        
        int a = in.nextInt();
        int b = in.nextInt();
        int c = in.nextInt();
        
        int d = a%10;
        int e = b%10;
        int f = c%10;
        
        if(d == e || e == f || f == d)
            System.out.println("True");
        else 
            System.out.println("False");
    }
    
}
