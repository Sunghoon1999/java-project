package persistence;

import model.FireIncidentManager;
import org.json.JSONArray;
import org.json.JSONObject;
import java.io.FileWriter;
import java.io.IOException;

// REQUIRES: filePath is a valid path for writing JSON data
// MODIFIES: the file at filePath
// EFFECTS: Writes FireIncidentManager data to a JSON file in a pretty-printed format
public class JsonWriter {
    private String filePath;

    // REQUIRES: filePath is not null
    // MODIFIES: this
    // EFFECTS: Constructs a JsonWriter to write data to the given file path
    public JsonWriter(String filePath) {
        this.filePath = filePath;
    }

    // REQUIRES: manager is not null, and its data is serializable to JSON
    // MODIFIES: the file at filePath
    // EFFECTS: Writes FireIncidentManager data to file as JSON
    public void write(FireIncidentManager manager) throws IOException {
        JSONObject json = manager.toJson();
        try (FileWriter file = new FileWriter(filePath)) {
            file.write(json.toString(4)); // Pretty print with indentation
        }
    }
    
    // REQUIRES: none
    // MODIFIES: the file at filePath
    // EFFECTS: Clears the file by writing an empty "incidents" array to it
    public void clearFile() throws IOException {
        JSONObject json = new JSONObject();
        json.put("incidents", new JSONArray());
        try (FileWriter file = new FileWriter(filePath)) {
            file.write(json.toString(4));
        }
    }
}
