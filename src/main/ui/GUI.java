package ui;

import model.Inventory;

import javax.swing.*;

//A class initializing the graphical user interface for the inventory manager application 
public class GUI extends JFrame {

    private Inventory inventory;

    public static void main(String[] args) {
        new GUI();
    }

    // MODIFIES: this
    // EFFECTS: creates inventory and intializes the menu. prints all log events when exits  
    public GUI() {
        super("Inventory Manager");
        inventory = new Inventory(); 
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 600);

        setContentPane(new MainMenuPanel(this, inventory));

        setVisible(true);
    }
}
