/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package w3be;

/**
 *
 * @author Tauhid
 */
import java.util.Scanner;
public class w3be17 {
    public static void main(String[]args){
    
    long bi1,bi2;
    int i = 0, reminder = 0;
    int[] sum = new int[20];
    Scanner in = new Scanner(System.in);
    
    System.out.printf("Input first binary number: ");
    bi1 = in.nextLong();
    
    System.out.printf("Input second binary number: ");
    bi2 = in.nextLong();
    
    while(bi1 != 0 || 0 != bi2 )
    {
        sum[i++] =(int)((bi1 % 10 + bi2 % 10 + reminder)%2);
        reminder = (int)((bi1 % 10 + bi2 % 10 + reminder)/2);
        bi1 = bi1 / 10;
        bi2 = bi2 / 10;
    }
    if(reminder != 0){
        sum[i++]= reminder;
    }
    
    --i;
    System.out.print("Sum of two bynary nunber: ");
    while(i >= 0){
        System.out.print(sum[i--]);
    }
    System.out.print("\n");
    }    

}
