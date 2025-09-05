/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package abstraction.polymorphisms;

/**
 *
 * @author Tauhid
 */
public class p03 {
    public static void main(String[] args) {
        Pizza p1 = new Pizza();
        Pizza p2 = new Pizza("medium",2,2,3);
        Pizza p3 = new Pizza("small",3,3,4);
        
        System.out.println(p1.getDescription());
        System.out.println(p2.getDescription());
        System.out.println(p3.getDescription());
        
        
    }
}
class Pizza{
    
    private String size;
    private int cheeseToppings;
    private int pepporoniToppings;
    private int hamToppings;
    
    public Pizza(String size,int cheeseToppings, int pepporoniToppings,int hamToppings){
        this.size = size;
        this.cheeseToppings = cheeseToppings;
        this.pepporoniToppings = pepporoniToppings;
        this.hamToppings = hamToppings;
    }
    
    public String getSize(){
        return size;
    }
    public int getCheeseToppings(){
        return cheeseToppings;
    }
    public int getPeporoniToppings(){
        return pepporoniToppings;
    }
    public int getHamToppings(){
        return hamToppings;
    }
    
    public void setSize(String size){
    if(size.equals("small") || size.equals("medium") || size.equals("large")){
        this.size = size;
    }else{
        System.out.println("Invalid Size");
    }
    }
    
    public void setCheeseToppings(int cheeseToppings){
        this.cheeseToppings = cheeseToppings;
    }
    public void setPeporonniToppings(int pepporoniToppings){
        this.pepporoniToppings = pepporoniToppings;
    }
    public void setHamToppings(int hamToppings){
        this.hamToppings = hamToppings;
    }
    Pizza(){
        this("small",0,0,0);
    }
    
    public double calCost(){
        double cost = 0;
        switch(size){
            case "small":
                cost = 10;
                break;
                case "medium":
                cost = 12;
                break;
                case "large":
                cost = 14;
                break;
        }
        cost += (cheeseToppings + pepporoniToppings + hamToppings)*2;
        return cost;
    }
    
    public String getDescription(){
        return "pizza{ "+" size "+size+
                " CheeeseToppings "+cheeseToppings+
                " PepporoniToppings "+pepporoniToppings+
                " hamToppings "+hamToppings+
                " Cost "+calCost()+"}";
    }
    
    class PizzaOrder{
        private Pizza[] pizzas;
        public PizzaOrder(){
            pizzas = new Pizza[3];
        }
        public void addPizza(Pizza pizza) {
        for (int i = 0; i < pizzas.length; i++) {
            if (pizzas[i] == null) {
                pizzas[i] = pizza;
                break;
            }
        }
    }
        public double calcTotal() {
        double totalCost = 0;
        for (Pizza pizza : pizzas) {
            if (pizza != null) {
                totalCost += pizza.calCost();
            }
        }
        return totalCost;
    }
    }
}
