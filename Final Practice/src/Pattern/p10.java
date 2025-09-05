/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Pattern;

/**
 *
 * @author Tauhid
 */
public class p10 {
    public static void main(String[] args) {
        Fibonacci f  = new Fibonacci();
        int n = 10;
        for(int i= 0;i<= n;i++){
            System.out.println(f.run(i)+" ");
        }
    }
}

class Fibonacci{
    int run(int n){
        if(n<=1){
            return n;
        }
        return run(n-1)+run(n-2);
    }
}