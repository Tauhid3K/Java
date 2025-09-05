/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pattern;

/**
 *
 * @author Tauhid
 */
public class p04 {
    public static void main(String[] args) {
        NIRPyramid p = new NIRPyramid();
        p.pyramid(4);
    }
}
class NIRPyramid{
    void pyramid(int n){
        for (int i = n; i>=1;i--){
            for(int j = 1; j<=i; j++){
                System.out.print(j+" ");
            }
            System.out.println();
        }
    }
}