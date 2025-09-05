/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pattern;

/**
 *
 * @author Tauhid
 */
public class p07 {
    public static void main(String[] args) {
        PalindromTriangle p = new PalindromTriangle();
        p.triange(5);
    }
}

class PalindromTriangle{
    void triange(int n){
        for(int i = 1; i<=n; i++){
            for(int j = 1; j<=2*(n-i); j++){
                System.out.print(" ");
            }
            for(int j = i; j >= 1 ; j--){
                System.out.print(j+" ");
            }
            for(int j = 2; j<=i; j++){
                System.out.print(j+" ");
            }
            System.out.println();
        }
    }
}
