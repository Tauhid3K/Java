/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package abstraction.polymorphisms;

/**
 *
 * @author Tauhid
 */
public class a05 {
    public static void main(String[] args) {
        Cats c = new Cats();
        Dogs d = new Dogs();
        
        c.cats();
        d.dogs();
    }
}

abstract class Animal{
    abstract void cats();
    abstract void dogs();
}

class Cats extends Animal{
    
    @Override
    void cats(){
        System.out.println("Cats mew");
    }
    void dogs(){
        
    }
}

class Dogs extends Animal{
    
    void cats(){
        
    }
    @Override
    void dogs(){
        System.out.println("Dogs bark");
    }
}