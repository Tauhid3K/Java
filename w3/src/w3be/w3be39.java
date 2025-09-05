/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package w3be;

/**
 *
 * @author Tauhid
 */
public class w3be39 {
    public static void main(String[]args){
        int count = 0;
        
        for(int i = 1; i <= 4; i++){
            for(int j = 1; j <= 4; j++){
                for(int k = 1; k <= 4; k++){
                    if(i != j && j!= k && i!= k){
                        System.out.println(100*i+10*j+k);
                        count++;
                    }
                }
            }
        }
        System.out.println("Total number of the three digit nunmer is "+count);
    }
}
