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
public class c14 {
        public static void main(String[] args) {
        int n, a;
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        
        for(int i = 0; i<= 10; i++)
        {
            a=n*i;
            System.out.println(n+ " X " +i+" = "+a);
        }
        
    }
}
