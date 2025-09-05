/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pattern;

/**
 *
 * @author Tauhid
 */
public class p09 {
    public static void main(String[] args) {
        Pascal p = new Pascal();
        p.run(4);
    }
}

class Pascal{
    void run(int n){
        for(int i = 1; i<=n; i++){
            for(int j =1;j<= n-i; j++){
                System.out.print(" ");
            }
            int x=1;
            for(int k =1; k<=i; k++){
                System.out.print(x +" ");
                x = x *(i-k)/k;
            }
            System.out.println();
        }
    }
}
