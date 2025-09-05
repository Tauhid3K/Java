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
public class w3be36 {
    public static void main(String[]args){
        Scanner in = new Scanner(System.in);
        
        System.out.print("Input the latitude of coordinate 1: ");
        double a1 = Math.toRadians(in.nextDouble());
        System.out.print("Input the longitude of coordinate 1: ");
        double b1 = Math.toRadians(in.nextDouble());
        System.out.print("Input the latitude of coordinate 2: ");
        double a2 = Math.toRadians(in.nextDouble());
        System.out.print("Input the longitude of coordinate 2: ");
        double b2 = Math.toRadians(in.nextDouble());
        double r = 6371.01;
        
        double d = r*Math.acos(Math.sin(a1)*Math.sin(a2)+Math.cos(a1)*Math.cos(a2)*Math.cos(b1-b2));
        
        System.out.println("The Distance between those points is: "+d+ " kilometers");
    }
    
}
