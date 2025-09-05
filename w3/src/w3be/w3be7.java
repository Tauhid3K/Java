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
public class w3be7 {
    public static void main(String[]args) {
        Scanner in = new Scanner(System.in);
        
        System.out.print("Enter a number: ");
        int n1 = in.nextInt();
        
        for(int i=0; i<10; i++){
        System.out.println(n1+"X"+(i+1)+"="+(n1*(i+1)));
    }      
}
    
}
