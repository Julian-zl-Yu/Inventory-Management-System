package ui;

import model.Event;
import model.EventLog;
import model.Inventory;

import javax.swing.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

//A class initializing the graphical user interface for the inventory manager application 
public class GUI extends JFrame {

    private Inventory inventory;

    public static void main(String[] args) {
        new GUI();
    }

    // MODIFIES: this
    // EFFECTS: creates inventory and intializes the menu. prints all log events
    // when exits
    public GUI() {
        super("Inventory Manager");
        inventory = new Inventory();
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 600);

        setContentPane(new MainMenuPanel(this, inventory));

        setVisible(true);

        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                System.out.println("Log events:");
                for (Event event : EventLog.getInstance()) {
                    System.out.println(event);
                }
                System.exit(0);
            }
        });
    }
}
