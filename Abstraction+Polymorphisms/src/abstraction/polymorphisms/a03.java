/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package abstraction.polymorphisms;

/**
 *
 * @author Tauhid
 */
public class a03 {
    public static void main(String[] args) {
        A a = new A(100,80,65);
        B b = new B(100,80,65,75);
        
        System.out.println("A "+a.getPercentage());
        System.out.println("B "+b.getPercentage());
    }
}

abstract class Marks{
    abstract int getPercentage();
}

class A extends Marks{
    private int a,b,c;
    A(int a , int b, int c){
        this.a = a;
        this.b = b;
        this.c = c;
    }
    private int percentage;
    int getPercentage(){
        return percentage = (a+b+c)*100/300;
    }
}

class B extends Marks{
    private int a,b,c,d;
    
    B(int a , int b, int c, int d){
        this.a = a;
        this.b = b;
        this.c = c;
        this.d = d;
    }
    private int percentage;
    int getPercentage(){
        return percentage = (a+b+c+d)*100/400;
    }
}