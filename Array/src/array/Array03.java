/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package array;

/**
 *
 * @author Tauhid
 */
public class Array03 {
    public static void main(String[]args){
        int a1[] = {2,3,4,1,5,6};
        testArray.min(a1);
    }
}

class testArray{
    static void min(int a[]){
        int min = a[0];
        for(int i = 0; i< a.length; i++)
        {
             if (min > a[i])
                 min = a[i];
        }
        System.out.println(min);
    }
}