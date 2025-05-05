package model;

import org.json.JSONObject;

// Represents a fire incident with details such as location, severity, status, and reported time.
public class FireIncident {
    private String location;      // Location of the fire incident
    private String severity;      // Severity level (Low, Medium, High)
    private String status;        // Status (Ongoing, Under Control, Extinguished)
    private String reportedTime;  // Reported time of the incident
    private FireDepartment respondingDepartment; // Assigned fire department

    // REQUIRES: location, severity, reportedTime are not null.
    // MODIFIES: this
    // EFFECTS: Constructs a fire incident with the given location, severity, and reported time.
    public FireIncident(String location, String severity, String reportedTime) {
        this.location = location;
        this.severity = severity;
        this.reportedTime = reportedTime;
        this.status = "Ongoing";
    }

    // REQUIRES: none
    // MODIFIES: none
    // EFFECTS: Converts this fire incident to a JSON object.
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("location", location);
        json.put("severity", severity);
        json.put("status", status);
        json.put("reportedTime", reportedTime);
        if (respondingDepartment != null) {
            json.put("respondingDepartment", respondingDepartment.getName());
        } else {
            json.put("respondingDepartment", "No department assigned");
        }
        return json;
    }

    // REQUIRES: none
    // MODIFIES: none
    // EFFECTS: Returns the location.
    public String getLocation() {
        return location;
    }

    // REQUIRES: none
    // MODIFIES: none
    // EFFECTS: Returns the severity.
    public String getSeverity() {
        return severity;
    }

    // REQUIRES: none
    // MODIFIES: none
    // EFFECTS: Returns the status.
    public String getStatus() {
        return status;
    }

    // REQUIRES: none
    // MODIFIES: none
    // EFFECTS: Returns the reported time.
    public String getReportedTime() {
        return reportedTime;
    }

    // REQUIRES: none
    // MODIFIES: none
    // EFFECTS: Returns the assigned fire department.
    public FireDepartment getRespondingDepartment() {
        return respondingDepartment;
    }

    // REQUIRES: none
    // MODIFIES: this
    // EFFECTS: Updates the status of the incident.
    public void updateStatus(String status) {
        this.status = status;
        EventLog.getInstance().logEvent(new Event("Status updated to '" 
                + status + "' for incident at location: " + location));
    }

    // REQUIRES: none
    // MODIFIES: this
    // EFFECTS: Updates the severity of the incident.
    public void updateSeverity(String severity) {
        this.severity = severity;
        EventLog.getInstance().logEvent(new Event("Severity updated to '" 
                + severity + "' for incident at location: " + location));
    }

    // REQUIRES: department is not null.
    // MODIFIES: this
    // EFFECTS: Assigns a fire department to this incident.
    public void assignDepartment(FireDepartment department) {
        this.respondingDepartment = department;
        EventLog.getInstance().logEvent(new Event("Fire department '" 
                + department.getName() + "' assigned to incident at location: " + location));
    }
}
