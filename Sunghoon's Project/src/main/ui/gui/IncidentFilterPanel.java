package ui.gui;

import model.FireIncident;
import model.FireIncidentManager;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.util.List;

// REQUIRES: manager is not null and contains a list of FireIncident objects.
// MODIFIES: this panel (by adding components)
// EFFECTS: Provides a panel with a text field and a button that filters fire incidents
//          based on the exact location (after trimming) and updates the IncidentListPanel.
public class IncidentFilterPanel extends JPanel {
    private FireIncidentManager manager;
    private IncidentListPanel listPanel;
    private JTextField locationField;
    private JButton filterButton;

    // REQUIRES: manager and listPanel are not null.
    // MODIFIES: this
    // EFFECTS: Constructs a panel with a label, text field, and button to filter incidents by location.
    public IncidentFilterPanel(FireIncidentManager manager, IncidentListPanel listPanel) {
        this.manager = manager;
        this.listPanel = listPanel;
        setLayout(new FlowLayout());
        add(new JLabel("Location:"));
        
        locationField = new JTextField(10);
        add(locationField);
        
        filterButton = new JButton("Filter by Location");
        filterButton.addActionListener(this::filterIncidents);
        add(filterButton);
    }

    // REQUIRES: locationField is not empty.
    // MODIFIES: listPanel (by updating its table)
    // EFFECTS: Retrieves incidents from the manager that have a location exactly matching the input,
    //          and updates the IncidentListPanel with the filtered incidents.
    private void filterIncidents(ActionEvent e) {
        String inputLocation = locationField.getText().trim();
        if (inputLocation.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please enter a location.");
            return;
        }
        List<FireIncident> filteredIncidents = manager.getIncidentsByLocation(inputLocation);
        if (filteredIncidents.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No incidents found for location: " + inputLocation);
        }
        listPanel.updateTable(filteredIncidents);
    }
}
