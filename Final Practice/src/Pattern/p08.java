/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pattern;

/**
 *
 * @author Tauhid
 */
public class p08 {
    public static void main(String[] args) {
        Dimond d = new Dimond();
        d.star(4);
    }
}

class Dimond{
    void star(int n){
        for(int i = 1; i<=n; i++){
            for(int j =1; j<= n-i; j++){
                System.out.print(" ");
            }
            for(int j =1; j<=i ; j++){
                System.out.print("* ");
            }
            System.out.println();
        }
        for(int i = n-1; i>=1; i--){
            for(int j =1; j<= n-i; j++){
                System.out.print(" ");
            }
            for(int j =1; j<=i ; j++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}