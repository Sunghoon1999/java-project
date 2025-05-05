package ui.gui;

import model.FireIncident;
import model.FireIncidentManager;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

// REQUIRES: manager, listPanel, and formPanel are not null.
// MODIFIES: this panel
// EFFECTS: Provides a panel with an "Edit Incident" button that allows the user to edit the selected incident.
public class IncidentUpdatePanel extends JPanel {
    private FireIncidentManager manager;
    private IncidentListPanel listPanel;
    private IncidentFormPanel formPanel;

    // REQUIRES: manager, listPanel, formPanel are not null.
    // MODIFIES: this
    // EFFECTS: Constructs an IncidentUpdatePanel with a button to edit the selected incident.
    public IncidentUpdatePanel(FireIncidentManager manager, IncidentListPanel listPanel, IncidentFormPanel formPanel) {
        this.manager = manager;
        this.listPanel = listPanel;
        this.formPanel = formPanel;
        
        // Create an "Edit Incident" button
        JButton editButton = new JButton("Edit Incident");
        editButton.addActionListener(this::editIncident);
        
        // Set layout and add the button to the panel
        setLayout(new FlowLayout());
        add(editButton);
    }

    // REQUIRES: A row in the IncidentListPanel table is selected.
    // MODIFIES: The selected FireIncident (via updating its status, severity, etc.)
    // EFFECTS: Opens an IncidentDetailDialog to allow editing of the  
    //          selected incident, updates the table, and saves data.
    private void editIncident(ActionEvent e) {
        int index = listPanel.getSelectedRowIndex();
        if (index == -1) {
            JOptionPane.showMessageDialog(this, "Please select an incident to edit.");
            return;
        }
        // Retrieve the selected incident from the manager
        FireIncident incident = manager.getIncidents().get(index);
        
        // Open a modal dialog to edit the incident details
        new IncidentDetailDialog((JFrame) SwingUtilities.getWindowAncestor(this), incident);
        
        // Update the table with the latest incident data
        listPanel.updateTable(manager.getIncidents());
        
        // Save the updated data to file
        formPanel.saveData();
    }
}
