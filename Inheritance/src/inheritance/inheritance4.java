/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package inheritance;

/**
 *
 * @author Tauhid
 */
public class inheritance4 {
    public static void main(String[]args){
        HRManager hr = new HRManager();
        Employee e = new Employee();
        hr.work();
        hr.addEmployee();
        double salary = hr.getSalary();
        System.out.println("HR Manager's salary: " + salary);
        e.work();

    }
}

class Employee{
    void work(){
        System.out.println("Employee is working.");
    }
    double getSalary(){
        return 6000;
    }
}

class HRManager extends Employee{
       
    void work() {
        System.out.println("HR Manager is managing employee relations and hiring.");
    }
    void addEmployee(){
        System.out.println("HR Manager is adding a new employee.");
    }
}