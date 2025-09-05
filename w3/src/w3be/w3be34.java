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
public class w3be34 {
    public static void main(String[]args){
        Scanner in = new Scanner(System.in);
        
        System.out.println("This program is to determine hexagon area \n");
        System.out.print("Input the length of a side: ");
        double s = in.nextDouble();
        double area = (3 * Math.sqrt(3)/2)*s*s;
        System.out.println("The area of the Hexagon is: "+area);
    }
}
