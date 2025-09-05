/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Recursive;

/**
 *
 * @author Tauhid
 */
import java.util.Scanner;
public class r02 {
    public static int sum(int n){
        if(n<=1){
            return n;
        }
        return n + sum(n-1);
    }
    public static void main(String[]args){
        int number;
        Scanner in = new Scanner(System.in);
        number = in.nextInt();
        int result = sum(number);
        System.out.println("Sum of all form 1 to " + number + " is "+result);
    }
}
