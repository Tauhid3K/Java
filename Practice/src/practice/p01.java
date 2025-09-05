/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package practice;

/**
 *
 * @author Tauhid
 */
public class p01 {
    public static void main(String[] args){
        try{
            int a = 50/2;
            System.out.println("result= "+a);
            try{
                int[] b = {1,2,3,4};
                System.out.printf("b = "+b[5]);
            }catch(Exception e){
                System.out.println("Array exception");
            }
        }catch(Exception a){
            System.out.println("Can't be devide by zero");
        }
        finally{
            System.out.println("This is the finally block");
        }
        System.out.println("Rest of the code");
    }
    
}
