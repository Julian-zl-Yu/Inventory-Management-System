package persistence;

import model.Inventory;
import model.Item;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.stream.Stream;

import org.json.*;

// A class that represents a reader that reads inventory from JSON data stored in a file
public class JsonReader {
    private String source;

    // EFFECTS: constructs a reader to read from the file with the name of source
    public JsonReader(String source) {
        //stub
    }

    // EFFECTS: reads inventory from file and returns it;
    // throws IOException if an error occurs reading data from file
    public Inventory read() throws IOException {
        //stub
        return new Inventory();
    }

    // EFFECTS: parses inventory from JSON array and returns it
    private Inventory parseInventory(JSONArray jsonArray) {
        //stub
        return new Inventory();
    }

    // MODIFIES: Inventory
    // EFFECTS: parses item from JSON object and adds it to inventory
    private void addItem(Inventory inventory, JSONObject jsonObject) {
        //stub 
    }


}
