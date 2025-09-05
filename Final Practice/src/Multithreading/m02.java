/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Multithreading;

/**
 *
 * @author Tauhid
 */
public class m02 {
    public static void main(String[] args) {
        MyRun ta=new MyRun();
        Thread t1 = new Thread(ta);
        
        t1.start();
        t1.setName("Thread A");
        
        try {
            t1.join(); 
        } catch (InterruptedException e) {
            System.out.println("Thread interrupted.");
        }
        
        System.out.println(t1.getName()+"- value: "+ ta.getSum());
    }
    
}

class MyRun implements Runnable{
    
    private int sum = 0;
    public void run(){
        
        for(int x = 0; x < 10; x++){
            sum += x;
        }
       
    }
    public int getSum(){
        return sum;
    }
}
