/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Conditional_Statement;

import java.util.Scanner;

/**
 *
 * @author Tauhid
 */
public class c15 {
        public static void main(String[] args) {
        int n, a=0;
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        
        for(int i = 1; i<=n; i++)
        {
             System.out.println(2*i-1);
             a+=(2*i-1);
        }
            System.out.println("Sum "+a);
        
    }
}
