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
public class w3be55 {
    public static void main(String[]args){
        Scanner in = new Scanner(System.in);
        
        int a = in.nextInt();
        
        int h = a/3600;
        int m = (a%3600)/60;
        int s = (a%3600)%60;
        
        System.out.println(h+":"+m+":"+s);
    }
    
}
