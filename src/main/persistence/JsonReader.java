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
        this.source = source;
    }

    // EFFECTS: reads inventory from file and returns it;
    // throws IOException if an error occurs reading data from file
    public Inventory read() throws IOException {
        StringBuilder content = new StringBuilder();

        try (Stream<String> stream = Files.lines(Paths.get(source), StandardCharsets.UTF_8)) {
            stream.forEach(s -> content.append(s));
        }

        JSONArray jsonArray = new JSONArray(content.toString());
        return parseInventory(jsonArray);
    }

    // EFFECTS: parses inventory from JSON array and returns it
    private Inventory parseInventory(JSONArray jsonArray) {
        Inventory inventory = new Inventory();
        for (Object json : jsonArray) {
            JSONObject jsonObject = (JSONObject) json;
            addItem(inventory, jsonObject);
        }
        return inventory;
    }

    // MODIFIES: inventory
    // EFFECTS: parses item from JSON object and adds it to inventory
    private void addItem(Inventory inventory, JSONObject jsonObject) {
        String name = jsonObject.getString("name");
        double price = jsonObject.getDouble("price");
        int quantity = jsonObject.getInt("quantity");
        Item item = new Item(name, price, quantity);
        inventory.addItemToList(item);
    }
}
