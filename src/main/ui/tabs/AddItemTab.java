package ui.tabs;

import model.Inventory;
import model.Item;
import ui.MainMenuPanel;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

// A class representing the add item tab
public class AddItemTab extends JPanel {
    private JTextField nameField;
    private JTextField priceField;
    private JTextField quantityField;

    // EFFECTS: creates an add item tab with buttons that creates an item and then adds it to the inventory
    public AddItemTab(Inventory inventory, JFrame parent) {
        setLayout(new BorderLayout());

        createInputPanel();    
        addBtns(inventory, parent); 
    }

    // MODIFIES: this
    // EFFECTS: initializes the input panel for users to enter item properties to create an item
    private void createInputPanel() {
        JPanel inputPanel = new JPanel(new GridLayout(3, 2, 10, 10));

        JLabel nameLabel = new JLabel("Name:");
        nameField = new JTextField();

        JLabel priceLabel = new JLabel("Price:");
        priceField = new JTextField();

        JLabel quantityLabel = new JLabel("Quantity:");
        quantityField = new JTextField();

        inputPanel.add(nameLabel);
        inputPanel.add(nameField);
        inputPanel.add(priceLabel);
        inputPanel.add(priceField);
        inputPanel.add(quantityLabel);
        inputPanel.add(quantityField);

        add(inputPanel, BorderLayout.CENTER);
    }

    // MODIFIES: this
    // EFFECTS: initializes a button panel and then adds the Confirm and Backtomenu button to it
    private void addBtns(Inventory inventory, JFrame parent) {
        JPanel btnPanel = new JPanel();

        JButton confirmBtn = createConfirmButton(inventory);
        JButton backButton = createBackButton(parent, inventory);

        btnPanel.add(confirmBtn);
        btnPanel.add(backButton);

        add(btnPanel, BorderLayout.SOUTH);
    }

    // EFFECTS: Creates the Confirm button and its action listener
    private JButton createConfirmButton(Inventory inventory) {
        JButton confirmBtn = new JButton("Confirm");

        confirmBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                handleConfirmAction(inventory);
            }
        });

        return confirmBtn;
    }

    // EFFECTS: Handles the action performed when the Confirm button is clicked
    private void handleConfirmAction(Inventory inventory) {
        String name = nameField.getText();
        String priceText = priceField.getText();
        String quantityText = quantityField.getText();

        try {
            double price = Double.parseDouble(priceText);
            int quantity = Integer.parseInt(quantityText);

            if (price > 0 && quantity >= 0) {
                Item newItem = new Item(name, price, quantity);
                Item addedItem = inventory.addItemToList(newItem);
                if (addedItem == null) {
                    JOptionPane.showMessageDialog(this, "Item already exists.");
                } else {
                    JOptionPane.showMessageDialog(this, "Item added successfully!");
                    resetInputFields();
                }
            } else {
                JOptionPane.showMessageDialog(this, "Price must be > 0 and Quantity >= 0.");
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Invalid price or quantity format.");
        }
    }

    // EFFECTS: creates the Back to Menu button that goes back to menu by clicking
    private JButton createBackButton(JFrame parent, Inventory inventory) {
        JButton backButton = new JButton("Back to Menu");

        backButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                parent.setContentPane(new MainMenuPanel(parent, inventory)); 
                parent.revalidate();
                parent.repaint();
            }
        });

        return backButton;
    }
    

    // MODIFIES: this
    // EFFECTS: reset all text fields
    private void resetInputFields() {
        nameField.setText("");
        priceField.setText("");
        quantityField.setText("");
    }
}
