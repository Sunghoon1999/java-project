package model;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import org.json.JSONArray;
import org.json.JSONObject;

// REQUIRES: none
// MODIFIES: none
// EFFECTS: Manages a list of fire incidents.
public class FireIncidentManager {
    private List<FireIncident> incidents;

    // REQUIRES: none
    // MODIFIES: this
    // EFFECTS: Constructs a FireIncidentManager with an empty list of incidents.
    public FireIncidentManager() {
        incidents = new ArrayList<>();
    }

    // REQUIRES: incident is not null.
    // MODIFIES: this
    // EFFECTS: Adds the given fire incident to the list.
    public void addIncident(FireIncident incident) {
        incidents.add(incident);
        EventLog.getInstance().logEvent(new Event("Incident added at location: " + incident.getLocation()));
    }

    // REQUIRES: none
    // MODIFIES: none
    // EFFECTS: Returns the list of fire incidents.
    public List<FireIncident> getIncidents() {
        return incidents;
    }

    // REQUIRES: location is not null.
    // MODIFIES: none
    // EFFECTS: Returns a list of incidents whose location exactly matches the given location.
    //          Both the stored location and input are trimmed and converted to lower case.
    public List<FireIncident> getIncidentsByLocation(String location) {
        String loc = location.trim().toLowerCase();
        return incidents.stream()
                .filter(incident -> incident.getLocation() != null 
                        && incident.getLocation().trim().toLowerCase().equals(loc))
                .collect(Collectors.toList());
    }

    // REQUIRES: none
    // MODIFIES: this
    // EFFECTS: Clears the list of fire incidents.
    public void clearIncidents() {
        incidents.clear();
        EventLog.getInstance().logEvent(new Event("All fire incidents cleared."));
    }

    // REQUIRES: none
    // MODIFIES: none
    // EFFECTS: Returns a JSON representation of all fire incidents.
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        JSONArray incidentsArray = new JSONArray();
        for (FireIncident incident : incidents) {
            incidentsArray.put(incident.toJson());
        }
        json.put("incidents", incidentsArray);
        return json;
    }
}
