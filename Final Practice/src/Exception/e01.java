/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Exception;

/**
 *
 * @author Tauhid
 */
public class e01 {
    public static void main(String[] args) {
            
    try{
            int a[] = new int[5];
            a[5]=30/5;
            System.out.println("A "+a[5]);
    }catch(ArithmeticException e){
        System.out.println("Arithmetic Exception "+ e.getMessage());
    }catch(ArrayIndexOutOfBoundsException e){
        System.out.println("Array Index Out Of Bounds Exception "+e.getMessage());
    }
    finally{
        System.out.println("Excicution complete");
    }
    }
}
