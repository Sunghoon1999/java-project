package ui.gui;

import model.FireIncident;
import model.FireIncidentManager;
import javax.swing.*;
import java.awt.*;
import java.util.List;

// REQUIRES: manager is not null and contains a list of FireIncident objects.
// MODIFIES: this panel (by painting on it)
// EFFECTS: Draws a bar chart representing the severity of fire incidents.
//          Each bar's height is determined by the incident's severity, and the location is displayed below each bar.
public class ChartPanel extends JPanel {
    private FireIncidentManager manager;

    // REQUIRES: manager is not null.
    // MODIFIES: this
    // EFFECTS: Constructs a ChartPanel that displays a chart based on fire incidents from the manager.
    public ChartPanel(FireIncidentManager manager) {
        this.manager = manager;
        setPreferredSize(new Dimension(300, 300));
    }

    // REQUIRES: manager.getIncidents() returns a valid list of FireIncident objects.
    // MODIFIES: the panel's Graphics context
    // EFFECTS: Paints the bar chart representing the severity of each fire incident.
    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        List<FireIncident> incidents = manager.getIncidents();
        if (incidents.isEmpty()) {
            g.drawString("No data to display", 50, 50);
            return;
        }

        drawBars(g, incidents); // ✅ 별도 메서드로 분리
    }

    // REQUIRES: g is not null, incidents is non-empty
    // MODIFIES: g
    // EFFECTS: Draws bars for each fire incident based on severity
    private void drawBars(Graphics g, List<FireIncident> incidents) {
        int barWidth = 20;
        int gap = 10;
        int x = 10;

        for (FireIncident incident : incidents) {
            int height = getHeightBySeverity(incident.getSeverity());
            g.setColor(Color.BLUE);
            g.fillRect(x, getHeight() - height - 20, barWidth, height);
            g.setColor(Color.BLACK);
            g.drawString(incident.getLocation(), x, getHeight() - 5);
            x += barWidth + gap;
        }
    }

    // REQUIRES: severity is a valid string (e.g., "Low", "Medium", "High")
    // MODIFIES: none
    // EFFECTS: Returns bar height corresponding to the severity
    private int getHeightBySeverity(String severity) {
        String sev = severity.trim().toLowerCase();
        if (sev.equals("high")) {
            return 150;
        } else if (sev.equals("medium")) {
            return 100;
        } else {
            return 50;
        }
    }


    // REQUIRES: none
    // MODIFIES: this panel (by repainting)
    // EFFECTS: Requests the panel to be repainted, updating the chart display.
    public void updateChart() {
        repaint();
    }
}
