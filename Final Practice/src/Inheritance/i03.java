/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Inheritance;

/**
 *
 * @author Tauhid
 */
public class i03 {
    public static void main(String[] args) {
        Employe e = new Employe("Shariar", 23, 1786343902, "Pabna", 20000, "Elctrical");
        Manager m = new Manager("Tauhid", 24, 122471321, "Dumki", 50000, "Electronics");
        
        System.out.println("Employee ");
        e.Display();
        e.printSalary();
        System.out.println("Specilaziation "+ e.Specilaziation);
        System.out.println("\n");
        System.out.println("Manager ");
        m.Display();
        m.printSalary();
        System.out.println("Department "+ m.Department);
    }
}

class Member{
    String Name;
    int Age;
    int Phonenumber;
    String Address;
    double Salary;
    
    public Member(String Name, int Age, int Phonenumber, String Address, double Salary){
        this.Name= Name;
        this.Age=Age;
        this.Phonenumber= Phonenumber;
        this.Address=Address;
        this.Salary=Salary;
    }
    
    double printSalary(){
        return Salary;
    }
    
    void Display(){
        System.out.println("Name "+Name);
        System.out.println("Age "+Age);
        System.out.println("Phone Number "+Phonenumber);
        System.out.println("Address "+Address);
        
    }
}

class Employe extends Member{
    String Specilaziation;

    public Employe(String Name, int Age, int Phonenumber, String Address, double Salary, String Specilaziation){
        super(Name,Age,Phonenumber,Address,Salary);
        this.Specilaziation=Specilaziation;
    }
}

class Manager extends Member{

    String Department;
    public Manager(String Name, int Age, int Phonenumber, String Address, double Salary,String Department ){
        super(Name,Age,Phonenumber,Address,Salary);
        this.Department = Department;
    }
}

