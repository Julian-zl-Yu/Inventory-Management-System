package persistence;

import model.Inventory;
import model.Item;
import org.json.JSONArray;
import org.json.JSONObject;

import java.io.*;

// A class that represents a writer that writes inventory data to Json file
public class JsonWriter {
    private PrintWriter writer;
    private String dest;

    // EFFECTS: constructs a writer object to output data to destination json file
    public JsonWriter(String dest)  {
        this.dest = dest;
    }


    // MODIFIES: this
    // EFFECTS: writes inventory data to Json file
    public void write(Inventory inventory) {
        JSONArray jsonArray = inventoryToJson(inventory);
        writer.print(jsonArray.toString(4));
    }

    // MODIFIES: this
    // EFFECTS: opens writer. Throws IOException if it occurs 
    public void open() throws IOException {
        writer = new PrintWriter(new File(dest));
    }

    // MODIFIES: this
    // EFFECTS: closes writer
    public void close() {
        writer.close();
    }

    // EFFECTS: transforms inventory into Json array
    private JSONArray inventoryToJson(Inventory inventory) {
        JSONArray jsonArray = new JSONArray();
        for (Item item : inventory.getItemList()) {
            JSONObject jsonObject = new JSONObject();
            jsonObject.put("name", item.getName());
            jsonObject.put("price", item.getPrice());
            jsonObject.put("quantity", item.getQuantity());
            jsonArray.put(jsonObject);
        }
        return jsonArray;
    }
}
