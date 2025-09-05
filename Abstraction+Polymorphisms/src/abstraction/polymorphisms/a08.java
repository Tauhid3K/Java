/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package abstraction.polymorphisms;

/**
 *
 * @author Tauhid
 */
public class a08 {
    public static void main(String[] args) {
        TV t = new TV();
        t.powerOn();
        t.powerOff();
    }
}
interface smartTvRemote{
    void powerOn();
}

interface TvRemote{
    void powerOff();
}

class TV implements TvRemote{
    public void powerOn(){
        System.out.println("ON");
    }
    public void powerOff(){
        System.out.println("OFF");
    }
}