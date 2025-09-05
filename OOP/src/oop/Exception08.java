/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package oop;

/**
 *
 * @author Tauhid
 */
import java.util.*;
public class Exception08 {
     public static void checkDuplicates(List<Integer> numbers) throws Exception {
        Set<Integer> uniqueNumbers = new HashSet<>();
        for (int number : numbers) {
            if (!uniqueNumbers.add(number)) {
                throw new Exception("Duplicate number found: " + number);
            }
        }
    }

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            System.out.println("Enter numbers separated by space:");
            List<Integer> numbers = new ArrayList<>();
            while (scanner.hasNextInt()) {
                numbers.add(scanner.nextInt());
            }
            checkDuplicates(numbers);
            System.out.println("No duplicates found.");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
}
