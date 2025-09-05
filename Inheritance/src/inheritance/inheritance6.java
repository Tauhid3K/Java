/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package inheritance;

/**
 *
 * @author Tauhid
 */
public class inheritance6 {
    public static void main (String[]args){
        Cheetah c = new Cheetah();
        c.move();
    }
}

class Animal{
    void move(){
        System.out.println("walk");
    }
}

class Cheetah extends Animal{
        void move(){
        System.out.println("run");
    }
}