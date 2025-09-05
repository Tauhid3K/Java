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
public class c12 {
    public static void main(String[] args) {
        System.out.println("Enter five numbers");
        Scanner sc = new Scanner(System.in);
        
        int sum = 0;

        for(int i = 0; i < 5; i++)
        {
            int n = sc.nextInt();
            sum += n;
        }
        
        double avg = sum/5;
        
            System.out.println("Sum "+sum);
            System.out.println("Avg "+ avg);
    }
}
