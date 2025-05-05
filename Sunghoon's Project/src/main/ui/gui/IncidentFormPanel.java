package ui.gui;

import model.FireIncident;
import model.FireIncidentManager;
import persistence.JsonReader;
import persistence.JsonWriter;
import javax.swing.*;
import java.awt.event.ActionEvent;
import java.io.IOException;

// REQUIRES: manager, listPanel, and chartPanel are not null.
// MODIFIES: this panel
// EFFECTS: Provides a form panel for users to add, save, load, and clear fire incident data.
public class IncidentFormPanel extends JPanel {
    private static final String JSON_STORE = null;
    private JTextField locationField;
    private JTextField severityField;
    private JTextField timeField;
    private FireIncidentManager manager;
    private IncidentListPanel listPanel;
    private JsonWriter jsonWriter;
    private JsonReader jsonReader;
    private ChartPanel chartPanel;
    
    // REQUIRES: manager, listPanel, chartPanel are not null.
    // MODIFIES: this
    // EFFECTS: Constructs an IncidentFormPanel with fields and buttons.
    public IncidentFormPanel(FireIncidentManager manager, IncidentListPanel listPanel, ChartPanel chartPanel) {
        this.manager = manager;
        this.listPanel = listPanel;
        this.chartPanel = chartPanel;
        this.jsonWriter = new JsonWriter(JSON_STORE);
        this.jsonReader = new JsonReader(JSON_STORE);

        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        initializeFields();
        initializeButtons();
    }

    // MODIFIES: this
    // EFFECTS: Initializes input fields and adds them to the panel.
    private void initializeFields() {
        locationField = new JTextField(10);
        severityField = new JTextField(10);
        timeField = new JTextField(10);

        add(new JLabel("Location:"));
        add(locationField);
        add(new JLabel("Severity (Low/Medium/High):"));
        add(severityField);
        add(new JLabel("Reported Time (YYYY-MM-DD):"));
        add(timeField);
    }

    // MODIFIES: this
    // EFFECTS: Initializes buttons with listeners and adds them to the panel.
    private void initializeButtons() {
        JButton addButton = new JButton("Add Incident");
        addButton.addActionListener(this::addIncident);

        JButton saveButton = new JButton("Save");
        saveButton.addActionListener(e -> saveData());

        JButton loadButton = new JButton("Load");
        loadButton.addActionListener(e -> loadData());

        JButton clearButton = new JButton("Clear Data");
        clearButton.addActionListener(e -> clearData());

        add(addButton);
        add(saveButton);
        add(loadButton);
        add(clearButton);
    }


    // REQUIRES: All text fields must contain non-empty strings.
    // MODIFIES: manager (adds a new incident), listPanel, chartPanel, file at JSON_STORE.
    // EFFECTS: Creates a new FireIncident from text fields, adds it to the manager,
    //          updates the table and chart, saves data, and clears fields.
    private void addIncident(ActionEvent e) {
        String location = locationField.getText().trim();
        String severity = severityField.getText().trim();
        String time = timeField.getText().trim();
        if (!location.isEmpty() && !severity.isEmpty() && !time.isEmpty()) {
            FireIncident incident = new FireIncident(location, severity, time);
            manager.addIncident(incident);
            listPanel.updateTable(manager.getIncidents());
            chartPanel.updateChart();
            saveData();
            clearFields();
        } else {
            JOptionPane.showMessageDialog(this, "Please fill all fields.");
        }
    }

    // REQUIRES: none
    // MODIFIES: manager (clears incidents), listPanel, file at JSON_STORE.
    // EFFECTS: Clears all incidents from the manager, updates the table, and clears the JSON file.
    private void clearData() {
        manager.clearIncidents();
        listPanel.updateTable(manager.getIncidents());
        try {
            jsonWriter.clearFile();
            JOptionPane.showMessageDialog(this, "All saved data cleared.");
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Failed to clear saved data.");
        }
    }

    // REQUIRES: manager and its incident data are valid.
    // MODIFIES: file at JSON_STORE, listPanel, chartPanel.
    // EFFECTS: Saves the current state of the manager to the JSON file,
    //          updates the table and chart, and displays a success message.
    public void saveData() {
        try {
            jsonWriter.write(manager);
            listPanel.updateTable(manager.getIncidents());
            chartPanel.updateChart();
            JOptionPane.showMessageDialog(this, "Data saved successfully.");
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Failed to save data.");
        }
    }

    // REQUIRES: The JSON file at JSON_STORE contains valid data.
    // MODIFIES: manager (its incident data), listPanel, chartPanel.
    // EFFECTS: Loads incident data from the JSON file into the existing manager (without replacing the manager object),
    //          updates the table and chart, and displays a success message.
    public void loadData() {
        try {
            FireIncidentManager loaded = jsonReader.read();
            manager.clearIncidents();
            for (FireIncident incident : loaded.getIncidents()) {
                manager.addIncident(incident);
            }
            listPanel.updateTable(manager.getIncidents());
            chartPanel.updateChart();
            JOptionPane.showMessageDialog(this, "Data loaded successfully.");
        } catch (IOException ex) {
            JOptionPane.showMessageDialog(this, "Failed to load data.");
        }
    }

    // REQUIRES: none
    // MODIFIES: this (clears text fields)
    // EFFECTS: Clears the text fields for location, severity, and reported time.
    private void clearFields() {
        locationField.setText("");
        severityField.setText("");
        timeField.setText("");
    }
}
