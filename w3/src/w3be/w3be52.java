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
public class w3be52 {
    public static void main(String[]args){
        Scanner in = new Scanner(System.in);
        
        int a = in.nextInt();
        int b = in.nextInt();
        int c = in.nextInt();
        
        if(a+b == c || a+c == b || b+c == a)
            System.out.println("true");
        else
            System.out.println("false");
        
    }
}
