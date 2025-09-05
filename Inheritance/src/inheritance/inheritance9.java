/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package inheritance;

/**
 *
 * @author Tauhid
 */
public class inheritance9 {
    public static void main(String[] args) {
        Truck t = new Truck("Toytota", "New", 2005,"Petrol");
        Car c = new Car("Ferari", "old", 2002, "Gasolin");
        Motorcycle m = new Motorcycle("Sizuki", "new", 2015,"Petrol");
        
        System.out.println("Truck ");
        t.Display();
        System.out.println("Fule Efficiencey  "+t.fuleEfficiency(500, 100));
        System.out.println("Distacne "+t.maxDistance(100, 60));
        t.Maxspeed();
        
        System.out.println("Car ");
        c.Display();
        System.out.println("Fule Efficiencey  "+c.fuleEfficiency(400, 100));
        System.out.println("Distacne "+c.maxDistance(120, 60));
        c.Maxspeed();
        
        System.out.println("Motorcycle ");
        m.Display();
        System.out.println("Fule Efficiencey  "+m.fuleEfficiency(600, 100));
        System.out.println("Distacne "+m.maxDistance(150, 60));
        m.Maxspeed();
    }
    
}

class Vehicle{
    private String make;
    private String model;
    private int year;
    private String fule;
    
    public Vehicle(String make, String model, int year, String fule){
        this.make=make;
        this.model = model;
        this.year= year;
        this.fule=fule;
    }
    
    public void Display(){
        System.out.println("Make " + make);
        System.out.println("Model " + model);
        System.out.println("Year " +year);
        System.out.println("Fule "+fule);
    }
    
    double fuleEfficiency(double distace, double fules){
        return distace/fules;
    }
    double maxDistance(double speed, double time){
        return speed*time;
    }
    double maxSpeed(){
        return 180;
    }
}

class Truck extends Vehicle{
    public Truck(String make, String model, int year, String fule){
        super(make,model,year,fule);
    }
    int Maxspeed(){
        return 100;
    }
}

class Car extends Vehicle{
    public  Car(String make, String model, int year, String fule){
        super(make, model, year, fule);
    }
    int Maxspeed(){
        return 120;
    }
}

class Motorcycle extends Vehicle{
    public Motorcycle(String make, String model, int year, String fule){
        super(make, model, year, fule);
    }
    int Maxspeed(){
        return 150;
    }
}
