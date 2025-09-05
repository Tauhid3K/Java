/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Multithreading;

/**
 *
 * @author Tauhid
 */
public class m03 {
    public static void main(String[] args) {
        mRunnable tA = new mRunnable();
        Thread t1 = new Thread(tA);
        t1.start();
        
    }
}

class mRunnable implements Runnable{
    public void run(){
        while(true){
            System.out.println("Good Morning");
            try {
                Thread.sleep(200); // Delay the execution
            } catch (InterruptedException e) {
                System.out.println("Thread interrupted.");
            }
            System.out.println("Welcome");
            try {
                Thread.sleep(200); // Delay the execution
            } catch (InterruptedException e) {
                System.out.println("Thread interrupted.");
            }
        }
    }
}
