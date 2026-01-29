package pkg;
import java.util.*;

public class ShoppingCartItem {
    private String name;
    private double cost;
    private int quantity;
    
    public ShoppingCartItem(){
        name = "nothing";
        cost = 0.0;
        quantity = 0;
    }
    public ShoppingCartItem(String name,double cost,int quantity){
        this.name = name;
        this.cost = cost;
        this.quantity = quantity;
    }
    
    public void cartToString(){
        System.out.println("You have "+quantity+" of "+name+" for $"+cost+" each.");
    }
    public String getItemName(){
        return name;
    }
    public double getCost(){
        return cost;
    }
    public int getQuantity(){
        return quantity;
    }
    public double getTotalCost(){
        double totalCost = quantity*cost;
        return totalCost;
    }
    public double getTotalWithTax(){
        return (quantity*cost)*1.12;
    }
    public double quantityToCostCalculator(int quantity){
        return quantity*this.cost;
    }
    
    public boolean compareItemCost(ShoppingCartItem item1){
        if(this.cost<item1.getCost()){
            return true;
        }
        else {
            return false;
        }
    }
    public ShoppingCartItem copyCart(){
        ShoppingCartItem newcart = new ShoppingCartItem(this.name,this.cost, this.quantity);
        return newcart;
    }
}
