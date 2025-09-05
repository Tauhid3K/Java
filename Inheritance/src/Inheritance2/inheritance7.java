/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Inheritance2;

/**
 *
 * @author Tauhid
 */
public class inheritance7 {
    public static void main(String[] args) {
        Person p = new Person("Tauhid", "Shahriar");
        Employee e = new Employee("Tauhid", "Shahriar", 2202075, "Electric Engeneer");
        System.out.println(p.getFirstName()+" "+p.getLastName());
        System.out.println(e.getEmployeeID()+" "+e.getLastName());
    }
}

class Person{
    private String firstName;
    private String lastName;
    
    public Person(String firstName,String lastName){
        this.firstName = firstName;
        this.lastName = lastName;
    }
    public String getFirstName(){
        return firstName;
    }
    
    public String getLastName(){
        return lastName;
    }
}

class Employee extends Person{
    private int ID;
    private String jobTitle;
    
    public Employee(String firstName,String lastName,int ID, String jobTitle){
        super(firstName, lastName);
        this.ID = ID;
        this.jobTitle = jobTitle;
    }
    
    public int getEmployeeID(){
        return ID;
    }
    
    public String getLastName(){
        return jobTitle;
    }
}