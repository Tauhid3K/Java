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

public class Exception07 {
    public static void checkFile(String fileName) throws Exception {
        File file = new File(fileName);
        if (file.length() == 0) {
            throw new Exception("File is empty: " + fileName);
        }
        System.out.println("File is not empty.");
    }

    public static void main(String[] args) {
        try {
            checkFile("example.txt");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
