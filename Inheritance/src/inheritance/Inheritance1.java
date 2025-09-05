/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package inheritance;

/**
 *
 * @author Tauhid
 */
public class Inheritance1 {

    
    public static void main(String[] args) {
        Cat C = new Cat();
        C.makesound();
    }
    
}

class Animal {
    void makesound (){
        System.out.println("The animal makes a sound.");
    }
}

class Cat extends Animal {
    void makesound(){
        System.out.println("The cat Meow");
    }
}