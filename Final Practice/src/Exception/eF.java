/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Exception;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class eF {

    public static void main(String[] args) {
        String filePath = "C:\\Users\\Tauhid\\OneDrive - cse.pstu.ac.bd\\Desktop\\sample.txt";
        try {
            readFile(filePath);
        } catch (FileNotFoundException e) {
            System.out.println(e.getMessage());
        } catch (EmptyFileException m) {
            System.out.println(m.getMessage());
        }
    }

    public static void readFile(String fileName) throws FileNotFoundException, EmptyFileException {
        File file = new File(fileName);

        if (!file.exists()) {
            throw new FileNotFoundException("File not exisis");
        } else if (file.length() == 0) {
            throw new EmptyFileException("File is empty ");
        }

        Scanner in = new Scanner(file);
        while (in.hasNextLine()) {
            System.out.println(in.hasNextLine());
        }
    }
}

class EmptyFileException extends Exception {

    public EmptyFileException(String m) {
        super(m);
    }
}

