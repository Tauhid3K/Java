/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pattern;

/**
 *
 * @author Tauhid
 */

public class p03 {
    public static void main(String[] args) {
        NIPyramid p = new NIPyramid();
        p.pyramid(4);
    }
}
class NIPyramid{
    void pyramid(int n){
        for (int i = 1; i<=n;i++){
            for(int j = 1; j<=i; j++){
                System.out.print(j+" ");
            }
            System.out.println();
        }
    }
}
