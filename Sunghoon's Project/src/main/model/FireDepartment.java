package model;

import java.util.*;
import org.json.JSONObject;

// Represents a fire department that can respond to fire incidents.
// Stores its name and a list of fire incidents it has responded to.
public class FireDepartment {
    private String name;
    private List<FireIncident> incidentsRespondedTo;

    // REQUIRES: none
    // MODIFIES: none
    // EFFECTS: returns a JSON object representing this fire department (name only)
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("name", name);
        return json;
    }

    // REQUIRES: name is not null (and preferably non-empty)
    // MODIFIES: this
    // EFFECTS: constructs a fire department with the given name and an empty list of responded incidents
    public FireDepartment(String name) {
        this.name = name;
        this.incidentsRespondedTo = new ArrayList<>();
    }

    // REQUIRES: incident is not null
    // MODIFIES: this, incident
    // EFFECTS: adds the given incident to this fire department's list of responded incidents,
    //          and assigns this department to the incident
    public void respondToIncident(FireIncident incident) {
        incidentsRespondedTo.add(incident);
        incident.assignDepartment(this);
        EventLog.getInstance().logEvent(new Event("Fire department '" + name 
                + "' responded to incident at location: " + incident.getLocation()));
    }

    // REQUIRES: none
    // MODIFIES: none
    // EFFECTS: returns the name of this fire department
    public String getName() {
        return name;
    }

    // REQUIRES: none
    // MODIFIES: none
    // EFFECTS: returns an unmodifiable list of incidents responded to by this fire department
    public List<FireIncident> getIncidentsRespondedTo() {
        return incidentsRespondedTo;
    }
}
