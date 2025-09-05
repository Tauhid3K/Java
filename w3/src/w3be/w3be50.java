/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package w3be;

/**
 *
 * @author Tauhid
 */
public class w3be50 {
    public static void main(String[]args){
        System.out.print("Devided by 3: ");
        for(int i=1; i<100; i++){
            if(i % 3 == 0)
                System.out.print(i+",");
        }
        System.out.print("\n");
        
        System.out.print("Devided by 5: ");
        for(int i=1; i<100; i++){
            if(i % 5 == 0)
                System.out.print(i+",");
        }
        System.out.print("\n");
        
        System.out.print("Devided by 3: ");
        for(int i=1; i<100; i++){
            if(i % 3 == 0 && i % 5 == 0)
                System.out.print(i+",");
        }
        System.out.print("\n");
    }
    
}
