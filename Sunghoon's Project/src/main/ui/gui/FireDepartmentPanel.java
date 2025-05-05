package ui.gui;

import model.FireIncident;
import model.FireIncidentManager;
import javax.swing.*;
import java.util.List;

// REQUIRES: manager is not null and contains a list of FireIncident objects.
// MODIFIES: this panel (by adding components)
// EFFECTS: Provides a button that, when clicked, displays the responding fire department for a selected incident.
public class FireDepartmentPanel extends JPanel {
    private FireIncidentManager manager;

    // REQUIRES: manager is not null.
    // MODIFIES: this
    // EFFECTS: Constructs a panel with a button to view the responding fire department.
    public FireDepartmentPanel(FireIncidentManager manager) {
        this.manager = manager;

        // Create a button that triggers viewing the responding fire department.
        JButton viewRespondingFireDepartmentButton = new JButton("View Responding Fire Department");
        viewRespondingFireDepartmentButton.addActionListener(e -> viewRespondingDepartment());

        add(viewRespondingFireDepartmentButton);
    }

    // REQUIRES: manager.getIncidents() returns a valid list.
    // MODIFIES: none
    // EFFECTS: Displays a dialog showing the responding department of a selected incident.
    private void viewRespondingDepartment() {
        List<FireIncident> incidents = manager.getIncidents();
        if (incidents.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No incidents available.");
            return;
        }

        // Allow the user to select an incident from the list.
        FireIncident incident = selectIncident(incidents);
        if (incident == null) {
            return;
        }

        // Determine the department name or show a default message if none is assigned.
        String departmentName = (incident.getRespondingDepartment() != null)
                ? incident.getRespondingDepartment().getName()
                : "No department assigned.";

        JOptionPane.showMessageDialog(this,
                "Responding Department: " + departmentName);
    }

    // REQUIRES: incidents is a non-empty list of FireIncident objects.
    // MODIFIES: none
    // EFFECTS: Displays an input dialog for the user to select an incident and returns the selected FireIncident.
    private FireIncident selectIncident(List<FireIncident> incidents) {
        // Create an array of incident details for selection.
        String[] incidentDetails = incidents.stream()
                .map(incident -> incident.getLocation() + " (" + incident.getStatus() + ")")
                .toArray(String[]::new);

        // Show a dialog for the user to select an incident.
        String selectedIncident = (String) JOptionPane.showInputDialog(
                this,
                "Select incident:",
                "Incident Selection",
                JOptionPane.PLAIN_MESSAGE,
                null,
                incidentDetails,
                null
        );

        if (selectedIncident == null) {
            return null;
        }

        int index = -1;
        // Find the index of the selected incident.
        for (int i = 0; i < incidents.size(); i++) {
            if (incidentDetails[i].equals(selectedIncident)) {
                index = i;
                break;
            }
        }

        // Return the incident if found; otherwise, return null.
        return (index >= 0) ? incidents.get(index) : null;
    }
}
