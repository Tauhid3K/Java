/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Inheritance;

/**
 *
 * @author Tauhid
 */
public class i07 {

    public static void main(String[] args) {
        Point point1 = new Point(0, 0);
        Point point2 = new Point(0, 5);
        Point point3 = new Point(5, 5);
        Point point4 = new Point(5, 0);
        
        Trapezoid Tra = new Trapezoid(point1,point2,point3,point4);
        System.out.println("Trapizium are"+Tra.getArea());
    }

}

class Point {

    private int x;
    private int y;

    public Point(int x, int y) {
        this.x = x;
        this.y = y;
    }

    int getX() {
        return x;
    }

    int getY() {
        return y;
    }
}

class Quadrilateral {

    private Point p1, p2, p3, p4;

    public Quadrilateral(Point p1, Point p2, Point p3, Point p4) {
        this.p1 = p1;
        this.p2 = p2;
        this.p3 = p3;
        this.p4 = p4;
    }

    public Point getP1() {
        return p1;
    }

    public Point getP2() {
        return p2;
    }

    public Point getP3() {
        return p3;
    }

    public Point getP4() {
        return p4;
    }

    double A() {
        return (double) Math.sqrt((Math.pow((getP2().getX() - getP1().getX()), 2)) + (Math.pow((getP2().getY() - getP1().getY()), 2)));
    }

    double B() {
        return (double) Math.sqrt((Math.pow((getP3().getX() - getP2().getX()), 2)) + (Math.pow((getP3().getY() - getP2().getY()), 2)));
    }

    double C() {
        return (double) Math.sqrt((Math.pow((getP4().getX() - getP3().getX()), 2)) + (Math.pow((getP4().getY() - getP3().getY()), 2)));
    }

    double D() {
        return (double) Math.sqrt((Math.pow((getP1().getX() - getP4().getX()), 2)) + (Math.pow((getP1().getY() - getP4().getY()), 2)));
    }

}

class Trapezoid extends Quadrilateral {

    public Trapezoid(Point p1, Point p2, Point p3, Point p4) {
        super(p1, p2, p3, p4);
    }

    double getArea() {
        return (0.5 * (A() + C()) * B());
    }

}

class Parallelogram extends Trapezoid {

    public Parallelogram(Point p1, Point p2, Point p3, Point p4) {
        super(p1, p2, p3, p4);
    }

    double getArea() {
        return A() * B();
    }
}

class Rectangle extends Trapezoid {

    public Rectangle(Point p1, Point p2, Point p3, Point p4) {
        super(p1, p2, p3, p4);
    }

    double getArea() {
        return A() * B();
    }

}

class Square extends Rectangle {

    public Square(Point p1, Point p2, Point p3, Point p4) {
        super(p1, p2, p3, p4);
    }

    double getArea() {
        return A() * A();
    }

}
