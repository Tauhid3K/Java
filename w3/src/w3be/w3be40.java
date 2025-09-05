/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package w3be;

/**
 *
 * @author Tauhid
 */
import java.nio.charset.Charset;
public class w3be40 {
    public static void main(String[]args){
        System.out.println("List of available charecter sets: ");
        for (String str : Charset.availableCharsets().keySet()){
            System.out.println(str);
        }
    }
}
