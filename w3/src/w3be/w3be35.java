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
public class w3be35 {
    public static void main(String[]args){
        Scanner in = new Scanner(System.in);
        
        System.out.print("Input the number od sides on the polygon: ");
        int n = in.nextInt();
        System.out.print("Input the length of one of the sides: ");
        double s = in.nextDouble();        
        double area = ((n*s*s)/(4* (Math.tan(Math.PI/n))));
        
        System.out.println("Are of the polygon is: "+area);
    }
    
}
