/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Exception;

/**
 *
 * @author Tauhid
 */
public class e03 {
    public static void main(String[] args) {
        try{
            throw new Exception("This is a custom exception message!");
        }catch(Exception e){
            System.out.println("Exception caught " +e.getMessage());
        }
        finally{
            System.out.println("Execution complete");
        }
    }
}
