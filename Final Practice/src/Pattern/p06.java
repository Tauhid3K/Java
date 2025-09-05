/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pattern;

/**
 *
 * @author Tauhid
 */
public class p06 {
    public static void main(String[] args) {
        ZOtriangle a = new ZOtriangle();
        a.triangle(4);
    }
}

class ZOtriangle{
    void triangle(int n){
        for(int i = 1; i<=n; i++){
            for(int j = 1 ; j<=n-i; j++)
            {
                System.out.print(" ");
            }
            for(int j = 1; j<=i;j++){
                if((i+j) % 2 == 0){
                    System.out.print(1+" ");
                }else{
                System.out.print(0+" ");
                }
            }
            System.out.println();
        }
    }
}
