/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package array;

/**
 *
 * @author Tauhid
 */
public class Array07 {
    public static void main(String[]args){
        char[]copyFrom ={'d','e','c','a','f','f','e','i','n','a','t','e','d'};
        char[]copyTo = new char[7];
        
        System.arraycopy(copyFrom,2,copyTo,0,7);
        System.out.println(String.valueOf(copyTo));
    }
}
