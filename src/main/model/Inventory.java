package model;

import java.util.ArrayList;

//A class that contains an arraylist representing a collection of items and methods to view and manage the items in the inventory  
public class Inventory {
    private ArrayList<Item> itemList;


    //EFFECTS: constructs an inventory object with its itemList (a list of items) initialized to an empty arraylist.    
    public Inventory(){
        //stub
    }

    //MODIFIES: this
    //EFFECTS: adds an item object with unique name to the list of items in the current inventory and then returns the item. 
    // Returns null if the list of items contains an item with same name as the name of the given item.    
    public Item addItemToList(Item item){
        //stub
        return new Item("", 1, 1);
    }

    //REQUIRES: the item to be removed must be within the list of items
    //MODIFIES: this
    //EFFECTS: removes an item from the current list of items and then returns the item removed. 
    // Returns null if no such item is found. 
    public Item removeItemFromList(Item item){
        //stub
        return new Item("", 1, 1);

    }

    //EFFECTS: returns an item with same name as the given name from the current list of items. Returns null if no such item found.
    public Item searchItemFromList(String name){
        //stub
        return new Item("", 1, 1);
    }


    //EFFECTS: return itemList contaning current list of items 
    public ArrayList<Item> getItemList(){
        //stub
        return this.itemList;
    } 

    public int getSize(){
        return this.itemList.size();
    }

    public Item getItem(int index){
        return this.itemList.get(index);
    }

    

    
    







}
