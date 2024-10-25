package persistence;

import model.Inventory;
import model.Item;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

class TestJsonWriter {
    
    @Test
    void testWriterInvalidFile() {
        try {
            JsonWriter writer = new JsonWriter("./data/invalid\\invalidfileName.json");
            writer.open();  
            fail("IOException occurred");  
        } catch (IOException e) {
        }
    }

    @Test
    void testWriterValidFile() {
        try {
            Inventory inventory = new Inventory();
            JsonWriter writer = new JsonWriter("./data/testWriterEmptyInventory.json");
            writer.open();
            writer.write(inventory);
            writer.close();

            JsonReader reader = new JsonReader("./data/testWriterEmptyInventory.json");
            inventory = reader.read();
            assertEquals(0, inventory.getItemList().size());
        } catch (IOException e) {
            fail("IOException should have been caught");
        }
    
        try {
            Inventory inventory = new Inventory();
            inventory.addItemToList(new Item("Box", 10, 100));
            inventory.addItemToList(new Item("Bottle", 5, 50));
            JsonWriter writer = new JsonWriter("./data/testWriterRegularInventory.json");
            writer.open();
            writer.write(inventory);
            writer.close();

            JsonReader reader = new JsonReader("./data/testWriterRegularInventory.json");
            inventory = reader.read();
            assertEquals(2, inventory.getItemList().size());
            checkItem("Box", 10, 100, inventory.getItemList().get(0));
            checkItem("Bottle", 5, 50, inventory.getItemList().get(1));
        } catch (IOException e) {
            fail("IOException should have been caught");
        }
    }

    private void checkItem(String name, double price, int quantity, Item item) {
        assertEquals(name, item.getName());
        assertEquals(price, item.getPrice());
        assertEquals(quantity, item.getQuantity());
    }
}
