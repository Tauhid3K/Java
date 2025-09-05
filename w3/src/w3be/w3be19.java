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
public class w3be19 {
    public static void main(String[]args){
        int dec_num, quot, i = 1, j;
        int bin_num[] = new int[100];
        
        Scanner scan = new Scanner(System.in);
        
        System.out.print("Input a decimal number: ");
        dec_num = scan.nextInt();
        
        quot = dec_num;
        while (quot != 0 ){
            bin_num[i++] = quot % 2;
            quot = quot / 2;
        }
        System.out.print("Binary number is: ");
        for(j=i-1; j>0; j--){
        System.out.print(bin_num[j]);
        }
        System.out.print("\n");
    }

}
