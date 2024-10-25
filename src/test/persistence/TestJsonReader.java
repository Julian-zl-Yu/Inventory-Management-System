package persistence;

import model.Inventory;
import model.Item;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class TestJsonReader {
    @Test
    void testFileNotExists() {
        JsonReader reader = new JsonReader("./data/invalidName.json");
        
        try {
            Inventory inventory = reader.read();
            fail("IOException is not detected");
        } catch (IOException e) {
            
        }
    }

    @Test
    void testValidFile() {
        JsonReader reader = new JsonReader("./data/testReaderEmptyInventory.json");
        try {
            Inventory inventory = reader.read();
            assertEquals(0, inventory.getSize());
        } catch (IOException e) {
            fail("IOException occured");
        }

        reader = new JsonReader("./data/testReaderRegularInventory.json");
        try {
            Inventory inventory = reader.read();
            assertEquals(2, inventory.getSize());
            List<Item> items = inventory.getItemList();
            checkItem("Box", 10, 100, items.get(0));
            checkItem("Bottle", 5, 50, items.get(1));
        } catch (IOException e) {
            fail("Couldn't read from file");
        }
    }
    
    void checkItem(String name, double price, int quantity, Item item) {
        assertEquals(name, item.getName());
        assertEquals(price, item.getPrice());
        assertEquals(quantity, item.getQuantity());
    }
}
