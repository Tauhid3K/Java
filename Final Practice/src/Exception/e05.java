/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Exception;

/**
 *
 * @author Tauhid
 */
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class e05 {
    public static void main(String[] args) {
        String filepath = "C:\\Users\\Tauhid\\OneDrive - cse.pstu.ac.bd\\Desktop\\number.txt";
        try{
            readFile(filepath);
        }catch(FileNotFoundException e){
            System.out.println("Error: The file 'sample.txt' was not found.");
        }
    }
    public static void readFile(String fileName) throws FileNotFoundException {
        File file = new File(fileName);
        Scanner in = new Scanner(file);
    while(in.hasNextLine()){
        System.out.println(in.nextLine());
    }
        
    }
    
}

