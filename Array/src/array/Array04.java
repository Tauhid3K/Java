/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package array;

/**
 *
 * @author Tauhid
 */
public class Array04 {
    public static void main(String args[]){
        TestAnonymousA.printArray(new int[]{10,22,44,66});
}
}

class TestAnonymousA{
    static void printArray(int a[]){
        for(int i=0; i<a.length; i++)
            System.out.println(a[i]);
    }
}


