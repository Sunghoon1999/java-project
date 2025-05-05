package ui;

import java.io.IOException;
import java.util.List;
import java.util.Scanner;

import model.FireDepartment;
import model.FireIncident;
import model.FireIncidentManager;
import persistence.JsonReader;
import persistence.JsonWriter;

public class FireIncidentApp {
    private static final String JSON_STORE = "./data/fire_incidents.json";
    private JsonWriter jsonWriter;
    private JsonReader jsonReader;
    private FireIncidentManager manager;
    private Scanner scanner;

    // In Constructor: Initialize JSON writer and reader
    public FireIncidentApp() {
        manager = new FireIncidentManager();
        scanner = new Scanner(System.in);
        jsonWriter = new JsonWriter(JSON_STORE);
        jsonReader = new JsonReader(JSON_STORE);
        run();
    }

    // MODIFIES: this
    // EFFECTS: Saves fire incident data to JSON file
    private void saveData() {
        try {
            jsonWriter.write(manager);
            System.out.println("Fire incidents saved successfully.");
        } catch (IOException e) {
            System.out.println("Error saving fire incidents.");
        }
    }

    // MODIFIES: this
    // EFFECTS: Loads fire incident data from JSON file
    private void loadData() {
        try {
            manager = jsonReader.read();
            System.out.println("Fire incidents loaded successfully.");
        } catch (IOException e) {
            System.out.println("Error loading fire incidents.");
        }
    }

    // MODIFIES: this
    // EFFECTS: Displays the menu and processes user input.
    private void run() {
        boolean running = true;
        while (running) {
            displayMenu();
            String command = scanner.nextLine();
            if (command.equals("q")) {
                running = false;
            } else {
                processCommand(command);
            }
        }
        System.out.println("Exiting Fire Incident Management System.");
    }

    // EFFECTS: Displays the main menu options.
    private void displayMenu() {
        System.out.println("\nFire Incident Management System");
        System.out.println("1. Report Fire Incident");
        System.out.println("2. View All Fire Incidents");
        System.out.println("3. View Fire Incidents by Location");
        System.out.println("4. Update Fire Incident Status");
        System.out.println("5. View Responding Fire Department");
        System.out.println("6. Save Fire Incident Data");
        System.out.println("7. Load Fire Incident Data");
        System.out.println("q. Quit");
        System.out.print("Enter choice: ");
    }

    // MODIFIES: this
    // EFFECTS: Processes user commands.
    private void processCommand(String command) {
        switch (command) {
            case "1":
                handleReportIncident();
                break;
            case "2":
                handleViewAllIncidents();
                break;
            case "3":
                handleViewIncidentsByLocation();
                break;
            case "4":
                handleUpdateIncidentStatus();
                break;
            case "5":
                handleViewRespondingFireDepartment();
                break;
            case "6":
                handleSaveData();
                break;
            case "7":
                handleLoadData();
                break;
        }
    }

    // EFFECTS: Handles reporting a new fire incident.
    private void handleReportIncident() {
        reportIncident();
    }

    // EFFECTS: Handles viewing all fire incidents.
    private void handleViewAllIncidents() {
        viewAllIncidents();
    }

    // EFFECTS: Handles viewing incidents by location.
    private void handleViewIncidentsByLocation() {
        viewIncidentsByLocation();
    }

    // EFFECTS: Handles updating an incident's status.
    private void handleUpdateIncidentStatus() {
        updateIncidentStatus();
    }

    // EFFECTS: Handles viewing the responding fire department.
    private void handleViewRespondingFireDepartment() {
        viewRespondingFireDepartment();
    }

    // EFFECTS: Handles saving the data.
    private void handleSaveData() {
        saveData();
    }

    // EFFECTS: Handles loading the data.
    private void handleLoadData() {
        loadData();
    }

    // MODIFIES: this
    // EFFECTS: Takes user input to report a new fire incident.
    private void reportIncident() {
        System.out.print("Enter location: ");
        String location = scanner.nextLine();
        System.out.print("Enter severity (Low/Medium/High): ");
        String severity = scanner.nextLine();
        System.out.print("Enter reported time (YYYY-MM-DD): ");
        String reportedTime = scanner.nextLine();
        
        FireIncident incident = new FireIncident(location, severity, reportedTime);
        manager.addIncident(incident);
        System.out.println("Fire incident reported successfully!");
    }

    // EFFECTS: Displays all recorded fire incidents.
    private void viewAllIncidents() {
        if (manager.getIncidents().isEmpty()) {
            System.out.println("No fire incidents recorded.");
            return;
        }
        for (FireIncident incident : manager.getIncidents()) {
            displayIncident(incident);
        }
    }

    // EFFECTS: Displays fire incidents filtered by location.
    private void viewIncidentsByLocation() {
        System.out.print("Enter location to search: ");
        String location = scanner.nextLine();
        
        List<FireIncident> filteredIncidents = manager.getIncidentsByLocation(location);
        if (filteredIncidents.isEmpty()) {
            System.out.println("No fire incidents found in this location.");
            return;
        }
        for (FireIncident incident : filteredIncidents) {
            displayIncident(incident);
        }
    }
    
    // EFFECTS: Displays details of a fire incident.
    private void displayIncident(FireIncident incident) {
        System.out.println("\nLocation: " + incident.getLocation());
        System.out.println("Severity: " + incident.getSeverity());
        System.out.println("Status: " + incident.getStatus());
        System.out.println("Reported Time: " + incident.getReportedTime());
    }

    // REQUIRES: User input must be a valid string for location, a valid integer for incident selection, 
    //           and a valid status choice.
    // MODIFIES: The selected FireIncident's status.
    // EFFECTS: Displays a list of fire incidents for a given location, allows the user to select an incident, 
    //          prompts the user to enter a new status, updates the status, and confirms the change.
    private void updateIncidentStatus() {
        System.out.print("Enter location of the fire incident: ");
        String location = scanner.nextLine();

        List<FireIncident> incidents = manager.getIncidentsByLocation(location);
        if (incidents.isEmpty()) {
            System.out.println("No fire incidents found in this location.");
            return;
        }

        int choice = selectIncident(incidents);
        if (choice == -1) {
            return;
        }

        FireIncident selectedIncident = incidents.get(choice - 1);
        String newStatus = promptForStatus();
        if (newStatus == null) {
            return;
        }

        selectedIncident.updateStatus(newStatus);
        System.out.println("Fire incident status updated to: " + selectedIncident.getStatus());

        assignFireDepartment(selectedIncident);
    }

    // REQUIRES: User must input a valid string representing the fire department name.
    // MODIFIES: The selected FireIncident's responding fire department.
    // EFFECTS: Assigns the fire department to the incident and displays the updated status and department name
    private void assignFireDepartment(FireIncident selectedIncident) {
        System.out.print("Enter the responding fire department name: ");
        String departmentName = scanner.nextLine();
        FireDepartment department = new FireDepartment(departmentName);
        department.respondToIncident(selectedIncident);

        System.out.println("Fire incident status updated to: " + selectedIncident.getStatus());
        System.out.println("Responding Fire Department: " + selectedIncident.getRespondingDepartment().getName());
    }

    // REQUIRES: A non-empty list of FireIncident objects.
    // EFFECTS: Displays the available fire incidents, allows the user to select one, 
    //          and returns the selected incident's index. Returns -1 if invalid input.
    private int selectIncident(List<FireIncident> incidents) {
        System.out.println("\nSelect a fire incident to update its status:");
        for (int i = 0; i < incidents.size(); i++) {
            System.out.println((i + 1) + ". " + incidents.get(i).getLocation()
                     + " (" + incidents.get(i).getStatus() + ")");
        }
        System.out.print("Enter the number of the incident: ");

        try {
            int choice = Integer.parseInt(scanner.nextLine());
            if (choice < 1 || choice > incidents.size()) {
                System.out.println("Invalid selection.");
                return -1;
            }
            return choice;
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Please enter a number.");
            return -1;
        }
    }

    // REQUIRES: User must input a valid integer corresponding to a status option.
    // EFFECTS: Displays the available status options, takes user input, 
    //          and returns the corresponding status string. Returns null if input is invalid.
    private String promptForStatus() {
        System.out.println("\nChoose a new status for the incident:");
        System.out.println("1. Ongoing");
        System.out.println("2. Under Control");
        System.out.println("3. Extinguished");
        System.out.print("Enter your choice: ");

        try {
            int statusChoice = Integer.parseInt(scanner.nextLine());
            switch (statusChoice) {
                case 1:
                    return "Ongoing";
                case 2:
                    return "Under Control";
                case 3:
                    return "Extinguished";
                default:
                    System.out.println("Invalid status selection.");
                    return null;
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Please enter a number.");
            return null;
        }
    }

    // EFFECTS: Displays a list of fire incidents for the given location, allows the user to select an incident, 
    //          and prints the name of the responding fire department if assigned. 
    //          If no incidents exist in the location, or no fire department has responded, 
    //          appropriate messages are displayed.
    private void viewRespondingFireDepartment() {
        System.out.print("Enter location of the fire incident: ");
        String location = scanner.nextLine();
    
        List<FireIncident> incidents = manager.getIncidentsByLocation(location);
        if (incidents.isEmpty()) {
            System.out.println("No fire incidents found in this location.");
            return;
        }
    
        int choice = selectFireIncident(incidents);
        if (choice == -1) {
            return;
        }
    
        displayRespondingDepartment(incidents.get(choice - 1));
    }
    
    // REQUIRES : A non-empty list of FireIncident objects
    // EFFECT : Displays a list of fire incidents with numbered options for selection. 
    //          If the user enters an invalid number, a message is displayed and -1 is returned.
    //          Otherwise, the selected incident's index (1-based) is returned.
    private int selectFireIncident(List<FireIncident> incidents) {
        System.out.println("\nSelect a fire incident:");
        for (int i = 0; i < incidents.size(); i++) {
            System.out.println((i + 1) + ". " + incidents.get(i).getLocation()
                    + " (" + incidents.get(i).getStatus() + ")");
        }
        System.out.print("Enter the number of the incident: ");
    
        try {
            int choice = Integer.parseInt(scanner.nextLine());
            if (choice < 1 || choice > incidents.size()) {
                System.out.println("Invalid selection.");
                return -1;
            }
            return choice;
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Please enter a number.");
            return -1;
        }
    }
    
    // REQUIRES: A valid FireIncident object.
    // EFFECTS: Prints the name of the fire department assigned to the incident. 
    //          If no fire department has responded, an appropriate message is displayed.
    private void displayRespondingDepartment(FireIncident selectedIncident) {
        FireDepartment respondingDepartment = selectedIncident.getRespondingDepartment();
        if (respondingDepartment == null) {
            System.out.println("No fire department has responded to this incident.");
        } else {
            System.out.println("Responding Fire Department: " + respondingDepartment.getName());
        }
    }
}    