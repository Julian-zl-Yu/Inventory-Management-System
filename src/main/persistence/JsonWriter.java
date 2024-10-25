package persistence;

import model.Inventory;
import model.Item;
import org.json.JSONArray;
import org.json.JSONObject;

import java.io.*;

// A class that represents a writer that writes inventory data to Json file
public class JsonWriter {
    // EFFECTS: constructs a writer object to output data to destination json file
    public JsonWriter(String dest)  {
        //stub
    }


    // MODIFIES: this
    // EFFECTS: writes inventory data to Json file
    public void write(Inventory inventory) {
        //stub
    }

    // MODIFIES: this
    // EFFECTS: opens writer. Throws IOException if it occurs 
    public void open() throws IOException {
        //stub
    }

    // MODIFIES: this
    // EFFECTS: closes writer
    public void close() {
        //stub
    }

    // EFFECTS: transforms inventory into Json array
    private JSONArray inventoryToJson(Inventory inventory) {
        //stub
        return new JSONArray();
    }
}
