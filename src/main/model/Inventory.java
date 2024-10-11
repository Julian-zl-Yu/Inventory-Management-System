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
    //EFFECTS: adds an item object with unique name to the list of items in the current inventory. Does nothing if the list of items already
    // contain an item with same name as the name of the given item.    
    public void addItemToList(Item item){
        //stub
    }

    //MODIFIES: this
    //EFFECTS: removes an item with same name as the given name from the current list of items. Does nothing if such item is not found. 
    public void removeItemFromList(String name){
        //stub
    }

    //EFFECTS: returns an item with same name as the given name from the current list of items. Returns null if no such item found.
    public Item searchItemFromList(String name){
        //stub
        return new Item("", 0, 0);
    }


    //EFFECTS: return itemList contaning current list of items 
    public ArrayList<Item> getItemList(){
        //stub
        return this.itemList;
    } 

    

    
    







}
