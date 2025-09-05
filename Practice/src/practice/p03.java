/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package practice;

/**
 *
 * @author Tauhid
 */
public class p03 {
    public static void main(String[] args){
        try{
            validate(5);
        }catch(UserDefinedException ex){
            System.out.println("Exception Handeled");
            System.out.println("Exception"+ ex);
        }
        System.out.println("Rest of the code");
    }
    
    static void validate(int a)throws UserDefinedException{
        if(a < 10){
            throw new UserDefinedException("not valid");
           }
        else{
            System.out.println("valid");
        }
    }
}

class UserDefinedException extends Exception{
    public UserDefinedException(String str){
        super(str);
    }
}