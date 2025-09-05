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
public class w3be11 {
    public static void main(String[]args){
        Scanner in = new Scanner(System.in);
        
        System.out.print("Input radious:");
        double r = in.nextDouble();
        double P = 2*Math.PI*r;
        double A = Math.PI*r*r;
        
        System.out.println("Perameter - " +P);
        System.out.println("Area - " +A);
        }
    
}
