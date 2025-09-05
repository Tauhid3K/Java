/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pattern;

/**
 *
 * @author Tauhid
 */
import java.util.Scanner;
public class p02 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int m =in.nextInt();
        NumberTriangle n = new NumberTriangle();
        n.triangle(m);
    }
}


class NumberTriangle {

    void triangle(int m) {
        for(int i =1; i <= m; i++){
            for(int j =1; j <= m-i; j++){
                System.out.print(" ");
            }
            for(int j =1; j <= i; j++){
                System.out.print(i+" ");
            }
            System.out.println();
        }
    }
}