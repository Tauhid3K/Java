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
public class w3be12 {
    public static void main(String[]args){
    Scanner in = new Scanner(System.in);{
        double sum = 0;
        
        for(int i=0; i<3; i++){
        System.out.print("Enter number"+(i+1)+"=");
        double number = in.nextDouble();
        
        sum += number;
    }
        double avg = sum/5;
        
        System.out.println("Avarage = "+ avg);
        
    }
    }
 
}
