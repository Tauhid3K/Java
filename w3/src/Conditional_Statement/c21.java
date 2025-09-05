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
public class c21 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int r = sc.nextInt();
        int i,j,k;

        for(i=1;i<=r;i++)
        {
            for(j=1;j<=r-i;j++)
                System.out.print(" ");
            for(k=1;k<=2*i-1;k++)
                System.out.print("*");
            System.out.println("");
        }
        for(i= r-1; i>0; i--)
        {
            for(j=1;j<=r-i;j++)
                System.out.print(" ");
            for(k=1;k<=2*i-1;k++)
                System.out.print("*");
            System.out.println("");
        }  
    }
}
