/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Exception;

/**
 *
 * @author Tauhid
 */
import java.util.Scanner;

public class e04 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Enter a number");
        int a = in.nextInt();

        try {
            Method.getMethodhod(a);
            System.out.println("The number is even");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        } finally {
            System.out.println("Execution complete");
        }

    }
}

class Method {

    public static void getMethodhod(int a) throws Exception {
        if (a % 2 != 0) {
            throw new Exception("the number is odd");
        }
    }
}
