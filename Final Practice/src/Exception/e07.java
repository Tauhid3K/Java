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
public class e07 {
    
    public static void main(String[] args) {
        String filePath = "";
        try{
            readFile(filePath);
        }catch(EmptyFileException e){
            System.out.println(e.getMessage());
        }catch(FileNotFoundException e){
            System.out.println(e.getMessage());
        }
    }
    public static void readFile(String fileName) throws FileNotFoundException,EmptyFileException  {
        File file = new File(fileName);
        if(!file.exists()){
            throw new FileNotFoundException("The file doesn't exixt");
        }else if (file.length() == 0){
            throw new EmptyFileException("The file is empty");
        }
        Scanner in = new Scanner(file);
        
        while(in.hasNextLine()){
            System.out.println(in.hasNext());
        }
        in.close();
}

static class EmptyFileException extends Exception {
    public EmptyFileException(String message) {
        super(message);
    }
}
}
