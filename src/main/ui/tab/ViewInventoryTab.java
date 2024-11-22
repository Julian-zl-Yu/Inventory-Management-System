package ui.tabs;

import model.Inventory;
import model.Item;
import persistence.JsonReader;
import persistence.JsonWriter;
import ui.MainMenuPanel;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.IOException;

// A class representing the viewinventory tab
public class ViewInventoryTab extends JPanel {

    private static final int DEFAULT_THRESHOLD = 10;

    private boolean highlightEnabled;

    // EFFECTS: creates a viewinventory tab with buttons that display the inventory, 
    //highlight items, load, and save data. 
    public ViewInventoryTab(Inventory inventory, JFrame parent) {
        setLayout(new BorderLayout());

        highlightEnabled = false;

        DefaultListModel<Item> listModel = this.createListModel(inventory);
        JList<Item> itemList = this.createItemList(listModel);

        this.removeItemByDoubleClick(itemList, listModel, inventory);

        JScrollPane scrollPane = new JScrollPane(itemList);
        add(scrollPane);

        add(this.createButtonPanel(inventory, parent, itemList, listModel), BorderLayout.SOUTH);
    }

    // MODIFIES: this
    // EFFECTS: creates and returns a DefaultListModel with all items in the inventory
    private DefaultListModel<Item> createListModel(Inventory inventory) {
        DefaultListModel<Item> listModel = new DefaultListModel<>();
        for (Item item : inventory.getItemList()) {
            listModel.addElement(item);
        }
        return listModel;
    }

    // MODIFIES: this
    // EFFECTS: creates a JList for the inventory and sets a custom cell renderer for highlighting
    private JList<Item> createItemList(DefaultListModel<Item> listModel) {
        JList<Item> itemList = new JList<>(listModel);
        itemList.setCellRenderer(createCellRenderer());
        return itemList;
    }

    // MODIFIES: inventory, listModel
    // EFFECTS: adds double click listener to remove items from the inventory
    private void removeItemByDoubleClick(JList<Item> itemList, DefaultListModel<Item> listModel, Inventory inventory) {
        itemList.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) { 
                    int index = itemList.locationToIndex(e.getPoint());
                    if (index >= 0) {
                        Item selectedItem = listModel.getElementAt(index);
                        inventory.removeItemFromList(selectedItem);
                        listModel.remove(index); 
                    }
                }
            }
        });
    }

    //EFFECTS: creates a highligh button to highlight all items when highlightEnabled is true 
    //and remove the highlight color when highlightEnabled is false
    private JButton createHighlightBtn(JList<Item> itemList) {
        JButton highlightBtn = new JButton("Highlight Items");
        highlightBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                highlightEnabled = !highlightEnabled;

                if (highlightEnabled) {
                    highlightBtn.setText("Disable Highlighting");
                } else {
                    highlightBtn.setText("Highlight Items");
                }

                itemList.repaint();
            }
        });

        return highlightBtn;
    }

    // EFFECTS: creates a custom cell renderer to highlight items when highlightEnabled is true 
    //and when items are below quantity threshold
    private ListCellRenderer<? super Item> createCellRenderer() {
        return new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(JList<?> list, Object value, int index, boolean isSelected,
                    boolean cellHasFocus) {
                Item item = (Item) value;
                String displayText = String.format("Item: %s | Price: %.2f | Quantity: %d", item.getName(),
                        item.getPrice(), item.getQuantity());
                Component comp = super.getListCellRendererComponent(list, displayText, index, isSelected, cellHasFocus);

                if (highlightEnabled && item.getQuantity() < DEFAULT_THRESHOLD) {
                    comp.setBackground(Color.RED); 
                } else {
                    comp.setBackground(Color.WHITE); 
                }
                return comp;
            }
        };
    }


    //EFFECTS: create a backtomenu button to go back to menu when being clicked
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

    // EFFECTS: creates and returns a panel with buttons for save, load, highlight, and back to menu
    private JPanel createButtonPanel(Inventory inventory, JFrame parent, JList<Item> itemList,
            DefaultListModel<Item> listModel) {
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new FlowLayout());

        JButton highlightBtn = this.createHighlightBtn(itemList);
        JButton backBtn = this.createBackButton(parent, inventory);

        JButton saveBtn = new JButton("Save");
        saveBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                saveInventory(inventory, parent);
            }
        });

        JButton loadBtn = new JButton("Load");
        loadBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                loadInventory(inventory, listModel, parent);
            }
        });

        buttonPanel.add(highlightBtn);
        buttonPanel.add(saveBtn);
        buttonPanel.add(loadBtn);
        buttonPanel.add(backBtn);

        return buttonPanel;
    }

    //EFFECTS: saves inventory data to a JSON file
    private void saveInventory(Inventory inventory, JFrame parent) {
        try {
            JsonWriter writer = new JsonWriter("inventory.json");
            writer.open();
            writer.write(inventory);
            writer.close();
            JOptionPane.showMessageDialog(parent, "Inventory saved successfully.",
                    "Save Success", JOptionPane.INFORMATION_MESSAGE);
        } catch (IOException e) {
            JOptionPane.showMessageDialog(parent, "Failed to save inventory.",
                    "Save Failed", JOptionPane.ERROR_MESSAGE);
        }
    }

    //EFFECTS: loads inventory data from the JSON file
    private void loadInventory(Inventory inventory, DefaultListModel<Item> listModel, JFrame parent) {
        try {
            JsonReader reader = new JsonReader("inventory.json");
            Inventory loadedInventory = reader.read();
            inventory.getItemList().clear();
            inventory.getItemList().addAll(loadedInventory.getItemList());
            listModel.clear(); 
            for (Item item : inventory.getItemList()) {
                listModel.addElement(item); 
            }
            JOptionPane.showMessageDialog(parent, "Inventory loaded successfully.",
                    "Load Success", JOptionPane.INFORMATION_MESSAGE);
        } catch (IOException e) {
            JOptionPane.showMessageDialog(parent, "Failed to load inventory.",
                    "Load Failed", JOptionPane.ERROR_MESSAGE);
        }
    }
}
