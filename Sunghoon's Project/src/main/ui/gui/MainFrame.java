package ui.gui;

import model.FireIncidentManager;
import model.Event;
import model.EventLog;

import javax.swing.*;
import java.awt.*;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

// REQUIRES: manager is not null and contains a valid list of fire incidents.
// MODIFIES: this frame
// EFFECTS: Constructs the main application window with panels for incident input,
//          listing, filtering, updating, and chart display. On window close, prints event log to console.
public class MainFrame extends JFrame {
    private IncidentListPanel listPanel;
    private IncidentUpdatePanel updatePanel;
    private IncidentFormPanel formPanel;
    private ChartPanel chartPanel;
    private IncidentFilterPanel filterPanel;

    // REQUIRES: manager is not null.
    // MODIFIES: this
    // EFFECTS: Creates a MainFrame that integrates all GUI components and initializes the display.
    public MainFrame(FireIncidentManager manager) {
        initializePanels(manager);        
        configureLayout();                 
        configureWindow(manager);        
        setupEventLogOnClose();           
    }

    // MODIFIES: this
    // EFFECTS: Initializes all sub-panels with the given manager
    private void initializePanels(FireIncidentManager manager) {
        listPanel = new IncidentListPanel();
        chartPanel = new ChartPanel(manager);
        formPanel = new IncidentFormPanel(manager, listPanel, chartPanel);
        updatePanel = new IncidentUpdatePanel(manager, listPanel, formPanel);
        filterPanel = new IncidentFilterPanel(manager, listPanel);
    }

    // MODIFIES: this
    // EFFECTS: Configures the layout and adds panels to the frame
    private void configureLayout() {
        setLayout(new BorderLayout());
        add(formPanel, BorderLayout.NORTH);
        add(listPanel, BorderLayout.CENTER);
        add(filterPanel, BorderLayout.WEST);
        add(updatePanel, BorderLayout.SOUTH);
        add(chartPanel, BorderLayout.EAST);
    }

    // MODIFIES: this
    // EFFECTS: Sets window properties and updates initial UI components
    private void configureWindow(FireIncidentManager manager) {
        setTitle("Fire Incident Management");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 500);
        setLocationRelativeTo(null);
        setVisible(true);
        listPanel.updateTable(manager.getIncidents());
        chartPanel.updateChart();
    }

    // MODIFIES: this
    // EFFECTS: Adds a window listener that prints the event log to the console on closing
    private void setupEventLogOnClose() {
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                System.out.println("----- EVENT LOG -----");
                for (Event event : EventLog.getInstance()) {
                    System.out.println(event);
                }
            }
        });
    }
}
