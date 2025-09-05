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
public class s01 {

    public static void main(String[] args) {
        System.out.println("Input parameter ");
        Scanner in = new Scanner(System.in);
        int n = in.nextInt();


        sort s = new sort();
        s.run(n,in);

    }
}

class sort {

    void run(int n, Scanner in) {
        int[] a = new int[n];
        System.out.println("Enput array values");
        for (int i = 0; i < n; i++) {
            a[i] = in.nextInt();
        }
        for (int i = 0; i < n-1; i++) {
            for (int j = 0; j < n -1; j++) {
                if (a[j] > a[j + 1]) {
                    int temp = a[j];
                    a[j] = a[j + 1];
                    a[j + 1] = temp;
                }
            }
        }
        System.out.println("Sorted array is");
        for (int i = 0; i < n; i++) {
            System.out.print(a[i]+", ");
        }

    }
}
