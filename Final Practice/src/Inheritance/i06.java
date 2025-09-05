/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Inheritance;

/**
 *
 * @author Tauhid
 */
public class i06 {
    public static void main(String[] args) {
        Square s = new Square();
        s.sprint();
        s.rprint();
        
    }
}

class Shape{
    void print(){
        System.out.println("This is shape");
    }
}

class Rectangle extends Shape{
    void rprint(){
        System.out.println("This is Rectangular shape");
    }
}

class Circle extends Shape{
    void cprint(){
        System.out.println("This is circular shape");
    }
}

class Square extends Rectangle{
    void sprint(){
        System.out.println("This is Square shape");
    }
}