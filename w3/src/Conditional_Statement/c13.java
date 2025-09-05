/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Conditional_Statement;

/**
 *
 * @author Tauhid
 */
import java.util.Scanner;
public class c13 {
    public static void main(String[] args) {
        int n, a;
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        
        for(int i = 1; i<=n; i++)
        {
            a=i*i*i;
            System.out.println("Number "+i+ "and cube is "+a);
        }
        
    }
}
