package ui;

import java.io.IOException;
import java.util.Scanner;

import model.Inventory;
import model.Item;
import persistence.JsonReader;
import persistence.JsonWriter;

//An inventory management application that allows the user to view all items in the current invetory and to 
//add, remove and change a specific item. The user will also be given the option to load inventory data from Json file,
//and save current inventory to a Json file.
public class InventoryManager {
    private Scanner input;
    private boolean keepRunning;
    private Inventory inventory;
    private static final String JSON_STORE = "./data/inventory.json"; 
    private JsonReader jsonReader;
    private JsonWriter jsonWriter;

    //EFFECTS: runs the inventory management application
    public InventoryManager() throws IOException{
        System.out.println("Hello! Welcome to your Inventory Manager! What would you like to do today?");
        inventory = new Inventory();
        keepRunning = true;
        input = new Scanner(System.in);
        jsonReader = new JsonReader(JSON_STORE);
        jsonWriter = new JsonWriter(JSON_STORE); 
        runManager();
    }

    //MODIFIES: this
    //EFFECTS: processes user input
    public void runManager() {

        while (keepRunning) {
            displayMenu();
        }
    }


    //EFFECTS: display the menu with seven options to the user
    public void displayMenu() {
        System.out.println("Please select an option (enter a single letter): ");
        System.out.println("v) View all items in the current inventory");
        System.out.println("a) Add a new item to the inventory");
        System.out.println("r) Remove an item from the inventory");
        System.out.println("c) Make changes to an item in the inventory");
        System.out.println("l) Load inventory from a file");
        System.out.println("s) Save inventory to a file");
        System.out.println("q) Quit the application");

        String inputLine = this.input.nextLine(); 
        char option = inputLine.charAt(0);
        
        processCommand(option);
    }

    //MODIFIES: this
    //EFFECTS: processes user commands to execute a specific method 
    public void processCommand(char option) {
        switch (option) {
            case 'v':
                this.viewInventory();
                break;

            case 'a':
                this.addItemToInventory();
                break;    
            
            case 'r':
                this.removeItemFromInventory();
                break;    

            case 'c':
                this.changeItem();
                break; 
            
            case 'l':
                this.loadInventory();
                break;

            case 's':
                this.saveInventory();
                break;

            case 'q':
                this.keepRunning = false;
                break;
                
            default:
                System.out.println("Invalid option. Please try again (enter a single letter): ");
                break;
        }
    }

    //MODIFIES: this, Inventory 
    //EFFECTS: adds an item to the inventory. 
    // Reports an error message if the inventory contains an item with the same name as the name of the given item. 
    public void addItemToInventory() {
        Item itemToAdd = this.enterItemProperties();

        Item checkIfAdded = this.inventory.addItemToList(itemToAdd);
        if (checkIfAdded == null) {
            System.out.println("Item with same name found in the inventory. Please change the name of the new item.");
        } else {
            System.out.println("New item has been added successfully!");
        }
    }

    //MODIFIES: this, Inventory 
    //EFFECTS: removes an item from the current inventory.
    // Reports an error message if the inventory does not contain the given item
    public void removeItemFromInventory() {
        System.out.println("Please enter the name of the item to remove: ");
        String nameToRemove = input.nextLine();

        Item checkIfRemoved = this.inventory.removeItemFromList(new Item(nameToRemove, 1, 1));
        if (checkIfRemoved == null) {
            System.out.println("No such item found in the inventory.");
        } else {
            System.out.println("Item has been removed successfully!");
        }
    }

    //EFFECTS: prints out the properties of each item within the current inventory in order. 
    // Reports a message if the inventory is empty  
    public void viewInventory() {
        if (inventory.getSize() == 0) {
            System.out.println("The inventory is empty.");
        } else {
            for (Item item: inventory.getItemList()) {
                System.out.println("Item: " + item.getName() + "   Price: " + item.getPrice() 
                        + "   Quantity: " + item.getQuantity());
            }
        }
    }

    //MODIFIES: this, Item, Inventory 
    //EFFECTS: allows user to edit the name, price and quantity of an item in the inventory. 
    // Reports an error message if no such item is found.  
    public void changeItem() {
        System.out.println("Please enter the name of the item to change");
        String nameToChange = input.nextLine();

        Item itemToChange = this.inventory.searchItemFromList(nameToChange);
        if (itemToChange == null) {
            System.out.println("No such item has been found.");
        } else {
            int indexOfItem = this.inventory.getIndex(itemToChange);
            System.out.println("This is the current item in inventory: ");
            System.out.println("Item: " + itemToChange.getName() + "   Price: " + itemToChange.getPrice() 
                    + "   Quantity: " + itemToChange.getQuantity());
        
            Item newItemToReplace = this.enterItemProperties();

            this.inventory.getItemList().set(indexOfItem, newItemToReplace);
            System.out.println("The item has been modified successfully!");
       

        }
    }


    //EFFECTS: allows user to enter the name, price and quantity of an item and then return the item
    public Item enterItemProperties() {
        System.out.println("Please enter item name: ");
        String nameToAdd = input.nextLine();
        System.out.println("Please enter item price (enter a number): ");
        double priceToAdd = input.nextDouble();
        input.nextLine();
        while (priceToAdd <= 0) {
            System.out.println("Invalid price. Please try again: ");
            priceToAdd = input.nextDouble();
            input.nextLine();
        }
        System.out.println("Please enter item quantity: ");
        int quantityToAdd = input.nextInt();
        input.nextLine();
        while (quantityToAdd < 0) {
            System.out.println("Invalid quantity. Please try again: ");
            quantityToAdd = input.nextInt();
            input.nextLine();
        }

        return new Item(nameToAdd, priceToAdd, quantityToAdd);
    }

    //MODIFIES: this
    //EFFECTS: loads inventory data from a Json file
    public void loadInventory() {
        try {
            inventory = jsonReader.read();
            System.out.println("The inventory has been loaded successfully!");
        } catch (IOException e) {
            System.out.println("Unable to load inventory");
        }
    }

    // MODIFIES: this
    // EFFECTS: saves the current inventory to a Json file
    public void saveInventory() {
        try {
            jsonWriter.open();
            jsonWriter.write(inventory);
            jsonWriter.close();
            System.out.println("The inventory has been saved successfully!");
        } catch (IOException  e) {
            System.out.println("Unable to save inventory");
        }
    }


}
