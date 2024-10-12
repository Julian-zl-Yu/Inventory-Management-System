package model;

// A class representing an item in the inventory with a name(string), price (int) and quantity 
public class Item {
    private String name;
    private double price;
    private int quantity;

    //REQUIRES: price must be greater than zero. quantity must be non-negative integer 
    //EFFECTS: constructs an item object with given name, price and quantity 
    public Item(String name, double price, int quantity) {
        this.setName(name);
        this.setPrice(price);
        this.setQuantity(quantity);
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return this.price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public int getQuantity() {
        return this.quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }








}
