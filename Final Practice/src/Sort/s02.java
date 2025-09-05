/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Sort;

import java.util.Scanner;

/**
 *
 * @author Tauhid
 */
public class s02 {
    public static void main(String[] args) {
        System.out.println("Enter parameter ");
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();
        
        Sort s = new Sort();
        s.Run(n, in);
    }
}

class Sort{
    void Run(int n, Scanner in){
        int[] a= new int[n];
        System.out.println("Enter array value");
        for(int i =0; i<n; i++)
        {
            a[i] = in.nextInt();
        }
        
        for(int i =0; i<n; i++)
        {
            for(int j =0; j<n-1; j++){
                if(a[j] < a[j+1]){
                    int temp = a[j];
                    a[j]= a[j+1];
                    a[j+1]= temp;
                }
            }
        }
        System.out.println("Decending Sorted ");
        for(int i =0; i<n; i++)
        {
            System.out.println(a[i]);
        }
        
        for(int i =0; i<n; i++)
        {
            for(int j =0; j<n-1; j++){
                if(a[j] > a[j+1]){
                    int temp = a[j];
                    a[j]= a[j+1];
                    a[j+1]= temp;
                }
            }
        }
        System.out.println("Assending Sorted ");
        for(int i =0; i<n; i++)
        {
            System.out.println(a[i]);
        }
        
    }
}