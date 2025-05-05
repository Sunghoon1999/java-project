package ui.gui;

import model.FireIncident;
import model.FireDepartment;
import javax.swing.*;
import java.awt.*;

// REQUIRES: parent is a valid JFrame, incident is not null.
// MODIFIES: this dialog
// EFFECTS: Creates a modal dialog that allows editing of the 
// given fire incident's status, severity, and responding department.
public class IncidentDetailDialog extends JDialog {
    private FireIncident incident;
    private JTextField statusField;
    private JTextField severityField;
    private JTextField departmentField;

    // REQUIRES: incident is not null.
    // MODIFIES: this
    // EFFECTS: Constructs the dialog with pre-populated fields from the incident.
    public IncidentDetailDialog(JFrame parent, FireIncident incident) {
        super(parent, "Incident Details", true);
        this.incident = incident;
        setLayout(new GridLayout(5, 2, 5, 5));

        // Create text fields pre-populated with the incident's current values.
        statusField = new JTextField(incident.getStatus());
        severityField = new JTextField(incident.getSeverity());
        departmentField = new JTextField(incident.getRespondingDepartment() != null 
                ? incident.getRespondingDepartment().getName() : "");

        // Create save button and add action listener to save changes.
        JButton saveButton = new JButton("Save");
        saveButton.addActionListener(e -> saveIncident());

        // Add components to the dialog.
        add(new JLabel("Status:"));
        add(statusField);
        add(new JLabel("Severity (Low/Medium/High):"));
        add(severityField);
        add(new JLabel("Responding Department:"));
        add(departmentField);
        add(new JLabel("")); // Empty label for layout alignment.
        add(saveButton);

        setSize(300, 200);
        setLocationRelativeTo(parent);
        setVisible(true);
    }

    // REQUIRES: none
    // MODIFIES: incident
    // EFFECTS: Updates the incident's status and severity based on text field values; assigns a new fire department
    // if a department name is provided; shows confirmation message and closes the dialog.
    private void saveIncident() {
        incident.updateStatus(statusField.getText());
        incident.updateSeverity(severityField.getText());
        String departmentName = departmentField.getText();
        if (!departmentName.isEmpty()) {
            FireDepartment department = new FireDepartment(departmentName);
            incident.assignDepartment(department);
        }
        JOptionPane.showMessageDialog(this, "Incident updated!");
        dispose();
    }
}
