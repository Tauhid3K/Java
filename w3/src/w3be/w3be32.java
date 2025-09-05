/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package w3be;

/**
 *
 * @author Tauhid
 */
import java.util.Scanner;
public class w3be32 {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Input first integer: ");
        int num1 = in.nextInt();
        System.out.print("Input second integer: ");
        int num2 = in.nextInt();
        if (num1 != num2) {
            System.out.println(num1 + " != " + num2);
        } else {
            System.out.println(num1 + " == " + num2);
        }

        if (num1 < num2) {
            System.out.println(num1 + " < " + num2);
        } else {
            System.out.println(num1 + " >= " + num2);
        }

        if (num1 <= num2) {
            System.out.println(num1 + " <= " + num2);
        } else {
            System.out.println(num1 + " > " + num2);
        }

        in.close();
    }
}
