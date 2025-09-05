/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package oop;

/**
 *
 * @author Tauhid
 */
public class Exception09 {
    public static void checkVowels(String input) throws Exception {
        if (!input.matches(".*[AEIOUaeiou].*")) {
            throw new Exception("String does not contain vowels: " + input);
        }
        System.out.println("String contains vowels.");
    }

    public static void main(String[] args) {
        try {
            checkVowels("example");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
