package ui;

import model.Inventory;
import ui.tabs.AddItemTab;
import ui.tabs.ViewInventoryTab;
import java.awt.event.*;
import javax.swing.*;
import java.awt.*;

//A class representing the menu of the application
public class MainMenuPanel extends JPanel {

    // EFFECTS: creates a menu panel object and adds the additem button and
    // viewinventory button to the menu
    public MainMenuPanel(JFrame parent, Inventory inventory) {
        setLayout(new BorderLayout());
        this.addTitle();

        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new GridLayout(2, 1, 10, 10));
        buttonPanel.add(this.createViewInventoryBtn(inventory, parent));
        buttonPanel.add(this.createAddItemBtn(inventory, parent));

        add(buttonPanel, BorderLayout.CENTER);
    }

    //MODIFIES: this
    //EFFECTS: adds title 
    private void addTitle() {
        JLabel titleLabel = new JLabel("Inventory Manager", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 20));
        add(titleLabel, BorderLayout.NORTH);
    }

    //EFFECTS: creates a viewinventory button in the menu to view the inventory 
    private JButton createViewInventoryBtn(Inventory inventory, JFrame parent) {
        ImageIcon viewInventoryIcon = new ImageIcon(
                new ImageIcon("images/inventory.png").getImage().getScaledInstance(50, 50, Image.SCALE_SMOOTH));
        JButton viewInventoryButton = new JButton("View Inventory", viewInventoryIcon);
        viewInventoryButton.setFont(new Font("Times New Roman", Font.BOLD | Font.ITALIC, 40));

        viewInventoryButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                parent.setContentPane(new ViewInventoryTab(inventory, parent));
                parent.revalidate();
                parent.repaint();
            }
        });

        return viewInventoryButton;
    }

    //EFFECTS: creates an additem button in the menu to initialize the input field for users to create an item 
    private JButton createAddItemBtn(Inventory inventory, JFrame parent) {
        ImageIcon addItemIcon = new ImageIcon(
                new ImageIcon("images/item.png").getImage().getScaledInstance(50, 50, Image.SCALE_SMOOTH));
        JButton addItemButton = new JButton("Add Item", addItemIcon);
        addItemButton.setFont(new Font("Times New Roman", Font.BOLD | Font.ITALIC, 40));

        addItemButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                parent.setContentPane(new AddItemTab(inventory, parent));
                parent.revalidate();
                parent.repaint();
            }
        });

        return addItemButton;
    }

}
