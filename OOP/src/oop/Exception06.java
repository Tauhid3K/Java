/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package oop;

/**
 *
 * @author Tauhid
 */
import java.io.*;
import java.util.Scanner;

public class Exception06 {
    public static void checkNumbers(String fileName) throws Exception {
        File file = new File(fileName);
        try (Scanner scanner = new Scanner(file)) {
            while (scanner.hasNextInt()) {
                int number = scanner.nextInt();
                if (number > 0) {
                    throw new Exception("Positive number found: " + number);
                }
            }
        }
    }

    public static void main(String[] args) {
        try {
            checkNumbers("numbers.txt");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
