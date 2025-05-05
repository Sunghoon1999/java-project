package ui.gui;

import model.FireIncident;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

// REQUIRES: none
// MODIFIES: this panel
// EFFECTS: Displays a list of fire incidents in a table format.
public class IncidentListPanel extends JPanel {
    private JTable table;
    private DefaultTableModel tableModel;

    // REQUIRES: none
    // MODIFIES: this
    // EFFECTS: Constructs an IncidentListPanel with a table for showing incidents.
    public IncidentListPanel() {
        setLayout(new BorderLayout());
        // Create a table model with column names.
        tableModel = new DefaultTableModel(new String[]{"Location", "Severity", "Status", "Reported Time"}, 0);
        // Create a table using the model.
        table = new JTable(tableModel);
        // Set selection mode to single selection.
        table.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        // Wrap the table in a scroll pane.
        JScrollPane scrollPane = new JScrollPane(table);
        // Add the scroll pane to the center of the panel.
        add(scrollPane, BorderLayout.CENTER);
    }

    // REQUIRES: incidents is a valid list of FireIncident objects.
    // MODIFIES: tableModel (clears existing rows and adds new ones)
    // EFFECTS: Updates the table to display the given list of fire incidents.
    public void updateTable(List<FireIncident> incidents) {
        tableModel.setRowCount(0); // Clear the table.
        for (FireIncident incident : incidents) {
            tableModel.addRow(new Object[]{
                    incident.getLocation(),
                    incident.getSeverity(),
                    incident.getStatus(),
                    incident.getReportedTime()
            });
        }
    }

    // REQUIRES: none
    // MODIFIES: none
    // EFFECTS: Returns the index of the selected row in the table, or -1 if no row is selected.
    public int getSelectedRowIndex() {
        return table.getSelectedRow();
    }
}
