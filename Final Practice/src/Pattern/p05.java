/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pattern;

/**
 *
 * @author Tauhid
 */
public class p05 {
    public static void main(String[] args) {
        NCPyramid p = new NCPyramid();
        p.pyramid(4);
    }
}

class NCPyramid{
    void pyramid(int n){
        int num = 1;
        for (int i = 1; i<=n;i++){
            for(int j = 1; j<=i; j++){
                System.out.print(num);
                num++;
            }
            System.out.println();
        }
    }
}