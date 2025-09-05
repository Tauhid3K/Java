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
public class c22 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        
        for(int i = 1; i<=n; i++)
        {
            for(int j = 1; j<=n-i; j++)
             {
                System.out.print(" ");
            }
            int x = 1;
            for(int k = 1; k <= i; k++)
            {
                System.out.print(x+" ");
                x=x*(i-k)/k;
            }
            System.out.println(" ");
        }
    }
}
