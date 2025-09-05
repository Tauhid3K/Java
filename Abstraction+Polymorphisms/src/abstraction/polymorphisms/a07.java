/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package abstraction.polymorphisms;

/**
 *
 * @author Tauhid
 */
public class a07 {
    public static void main(String[] args) {
       
        Area[] r = new Area[4];
        r[0]= new Area();
        r[0].RectangleArea(10, 20);
        r[1]= new Area();
        r[1].RectangleArea(5, 4);
        r[2]= new Area();
        r[2].RectangleArea(3, 5);
        r[3]= new Area();
        r[3].RectangleArea(2, 6);
        
        System.out.println("\n");
        
        Area[] c = new Area[5];
        c[0]=new Area();
        c[0].CircleArea(3);
        c[1]=new Area();
        c[1].CircleArea(4);
        c[2]=new Area();
        c[2].CircleArea(5);
        c[3]=new Area();
        c[3].CircleArea(6);
        c[4]=new Area();
        c[4].CircleArea(2);
        
        System.out.println("\n");
        
        Area[] s = new Area[4];
        s[0] = new Area();
        s[0].SquareArea(2);
        s[1] = new Area();
        s[1].SquareArea(3);
        s[2] = new Area();
        s[2].SquareArea(4);
        s[3] = new Area();
        s[3].SquareArea(4);

        
    }
}

abstract class Shape{
    abstract void RectangleArea(double a, double b);
    abstract void SquareArea (double a);
    abstract void CircleArea(double a);
    
}

class Area extends Shape{
    
    void RectangleArea(double a, double b){
        System.out.println("Area "+(a*b));
    }
    void SquareArea(double a){
        System.out.println("Area "+(a*a));
    }
    void CircleArea(double a){
        System.out.println("Area "+(3.14*a*a));
    }
}