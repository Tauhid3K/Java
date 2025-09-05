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
public class w3be13 {
    public static void main(String[]args){
        Scanner in = new Scanner(System.in);
        
        System.out.print("Input width:");
        double W = in.nextDouble();
        System.out.print("Input hight:");
        double H = in.nextDouble();
        
        double A = W*H;
        double p = 2*(W+H);
        
        System.out.println("Area is"+W+"*"+H+"="+A );
        System.out.println("Perimeter is 2*("+W+"+"+H+")="+p);
        }
    
}
