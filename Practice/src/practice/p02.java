/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package practice;

/**
 *
 * @author Tauhid
 */
public class p02 {
    public static void main(String[] args){
        try {
            int arr[]= {1,2,3,4};
            validate(arr);
        }catch(ArrayIndexOutOfBoundsException e){
            System.out.println("Array exception");
        }
        
        System.out.println("Rest of the code");
        }
    static void validate(int[] a)throws ArrayIndexOutOfBoundsException{
        System.out.println("A= "+a[2]);
    }
}
