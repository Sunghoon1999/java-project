package ui;

import model.FireIncidentManager;
import ui.gui.MainFrame;

public class Main {
    public static void main(String[] args) {
        FireIncidentManager manager = new FireIncidentManager();
        new MainFrame(manager);
    }
}
