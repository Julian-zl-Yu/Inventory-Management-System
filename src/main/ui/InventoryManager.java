package ui;

import java.util.Scanner;

//An inventory management application that allows the user to view all items in the current invetory and to add, remove and change 
//a specific item.  
public class InventoryManager {
    private Scanner input;
    private boolean keepRunning;

    //EFFECTS: runs the inventory management application
    public InventoryManager(){
        //stub
    }

    //MODIFIES: this
    //EFFECTS: processes user input
    public void runManager(){
        //stub 
    }


    //EFFECTS: display the menu to the user
    public void displayMenu(){
        //stub
    }

    //MODIFIES: this
    //EFFECTS: processes user commands 
    public void processCommand(){
        //stub
    }

    //MODIFIES: Inventory 
    //EFFECTS: adds an item to the inventory. 
    // Reports an error message if the inventory contains an item with the same name as the name of the given item. 
    public void addItemToInventory(){
        //stub
    }

    //MODIFIES: Inventory 
    //EFFECTS: removes an item from the current inventory.
    // Reports an error message if the inventory does not contain the given item
    public void removeItemFromInventory(){
        //stub
    }

    //EFFECTS: prints out the properties of each item within the current inventory in order. 
    // Reports a message if the inventory is empty  
    public void viewInventory(){
        //stub
    }

    //MODIFIES: Item, Inventory 
    //EFFECTS: allows user to edit the name, price and quantity of an item in the inventory. 
    // Reports an error message if no such item is found.  
    public void changeItem(){
        //stub 
    }

}
