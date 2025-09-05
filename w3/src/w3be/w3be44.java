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
public class w3be44 {
    public static void main(String[]args){
        Scanner in = new Scanner(System.in);
        System.out.print("Input number: ");
        
        int n = in.nextInt();
        int nn = n*10+n;
        int nnn = n*100+n*10+n;
        
        int sum = n+nn+nnn;
        
        System.out.println(n+"+"+nn+"+"+nnn);
    }
}
