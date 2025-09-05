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
public class e06 {
    public static void main(String[] args) {
        String filepath = "C:\\Users\\Tauhid\\OneDrive - cse.pstu.ac.bd\\Desktop\\test.txt";
        try{
            readFile(filepath);
        }catch(Exception e){
            System.out.println(e.getMessage());
        }
    }
    public static void readFile(String fileName) throws FileNotFoundException, Exception {
        File file = new File(fileName);
        Scanner in = new Scanner(file);
        boolean hasPositiveNumbers = false;
        
        while(in.hasNext()){

                int number = in.nextInt();
                if(number > 0){
                    throw new Exception("Error: The file contains a positive number: "+number);
                }else{
                    in.next();
                }
            
        }
            if(!hasPositiveNumbers){
                System.out.println("The file contain only non-positive numbers");
            }
        }
    }
