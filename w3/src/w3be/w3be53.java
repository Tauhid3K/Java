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
public class w3be53 {
    public static void main(String[]args){
        Scanner in = new Scanner(System.in);
        
        int a = in.nextInt();
        int b = in.nextInt();
        int c = in.nextInt();
        
        boolean abc = true;
        
        boolean result = test(a,b,c, abc);
        
        System.out.println(result);
        
    }
    
    public static boolean test(int a, int b, int c, boolean abc) {
        return abc ? (b > a && c > a) : b > a;
    }
}
