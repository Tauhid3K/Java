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
public class w3be15 {
    public static void main(String[]args){
        Scanner in = new Scanner(System.in);
        
        System.out.printf("Enter two number: ");
        
        int a = in.nextInt();
        int b = in.nextInt();
        
        System.out.printf("Before sapping: %d, %d\n",a,b);
        
        int temp;
        temp = a;
        a = b;
        b = temp;
        
        System.out.printf("After sapping: %d, %d\n",a,b);
        
    }
    
}
