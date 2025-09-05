/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Multithreading;

/**
 *
 * @author Tauhid
 */
public class mF {

    public static void main(String[] args) {
        MyRunna ta = new MyRunna();
        Thread t1 = new Thread(ta);
        t1.start();
        t1.setName("Thread A");
        
        try{
            t1.join();
        }catch(Exception e){
            System.out.println(e.getMessage());
        }
        
        System.out.println(t1.getName()+"- Value "+ta.getSum());
    }
}

class MyRunna implements Runnable {
    public int sum = 0;
    public void run() {
        for(int x = 0; 10 > x; x++){
            sum +=x;
        }
        }
    public int getSum(){
        return sum;
    }
}
