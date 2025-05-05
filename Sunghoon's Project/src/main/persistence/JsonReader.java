package persistence;

import model.FireIncident;
import model.FireIncidentManager;
import model.FireDepartment;
import org.json.JSONArray;
import org.json.JSONObject;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;

// REQUIRES: filePath is a valid path to a JSON file
// MODIFIES: none
// EFFECTS: Reads FireIncidentManager data from a JSON file
public class JsonReader {
    private String filePath;

    // REQUIRES: filePath is a valid path to a JSON file
    // MODIFIES: none
    // EFFECTS: Constructs a JsonReader to read data from the given file path
    public JsonReader(String filePath) {
        this.filePath = filePath;
    }

    // REQUIRES: the file at filePath exists and is a valid JSON representation
    // MODIFIES: none
    // EFFECTS: Reads and returns FireIncidentManager data from file
    public FireIncidentManager read() throws IOException {
        String content = new String(Files.readAllBytes(Paths.get(filePath)), StandardCharsets.UTF_8);
        JSONObject jsonObject = new JSONObject(content);
        return parseFireIncidentManager(jsonObject);
    }

    // REQUIRES: json is a valid JSONObject representing a FireIncidentManager
    // MODIFIES: none
    // EFFECTS: Parses JSON object and returns a FireIncidentManager instance
    private FireIncidentManager parseFireIncidentManager(JSONObject json) {
        FireIncidentManager manager = new FireIncidentManager();
        JSONArray incidentsArray = json.getJSONArray("incidents");
    
        for (int i = 0; i < incidentsArray.length(); i++) {
            JSONObject incidentJson = incidentsArray.getJSONObject(i);
            FireIncident incident = parseFireIncident(incidentJson);
            manager.addIncident(incident);
        }
        return manager;
    }    

    // REQUIRES: json is a valid JSONObject representing a FireIncident
    // MODIFIES: none
    // EFFECTS: Parses JSON object and returns a FireIncident instance
    private FireIncident parseFireIncident(JSONObject json) {
        String location = json.getString("location");
        String severity = json.getString("severity");
        String status = json.getString("status");
        String reportedTime = json.getString("reportedTime");
    
        FireIncident incident = new FireIncident(location, severity, reportedTime);
        incident.updateStatus(status);
    
        if (json.has("respondingDepartment")) {
            String departmentName = json.getString("respondingDepartment");
            incident.assignDepartment(new FireDepartment(departmentName));
        }
    
        return incident;
    }
}
