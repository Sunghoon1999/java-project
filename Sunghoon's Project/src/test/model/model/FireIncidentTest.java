package model.model;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import model.FireDepartment;
import model.FireIncident;
import model.FireIncidentManager;

import java.util.List;

public class FireIncidentTest {
    private FireIncident incident;
    private FireDepartment department;
    private FireIncidentManager manager;

    @BeforeEach
    public void setUp() {
        incident = new FireIncident("Seoul", "High", "2025-02-11");
        department = new FireDepartment("Seoul Fire Department");
        manager = new FireIncidentManager();
    }

    @Test
    public void testFireIncidentCreation() {
        assertEquals("Seoul", incident.getLocation());
        assertEquals("High", incident.getSeverity());
        assertEquals("Ongoing", incident.getStatus());
        assertEquals("2025-02-11", incident.getReportedTime());
        assertNull(incident.getRespondingDepartment());
    }

    @Test
    public void testUpdateStatus() {
        incident.updateStatus("Under Control");
        assertEquals("Under Control", incident.getStatus());

        incident.updateStatus("Extinguished");
        assertEquals("Extinguished", incident.getStatus());
    }

    @Test
    public void testAssignDepartment() {
        incident.assignDepartment(department);
        assertEquals(department, incident.getRespondingDepartment());
    }

    @Test
    public void testFireDepartmentRespondToIncident() {
        department.respondToIncident(incident);
        assertEquals(1, department.getIncidentsRespondedTo().size());
        assertEquals(incident, department.getIncidentsRespondedTo().get(0));
        assertEquals(department, incident.getRespondingDepartment());
    }

    @Test
    public void testFireIncidentManagerAddAndRetrieveIncidents() {
        manager.addIncident(incident);
        List<FireIncident> incidents = manager.getIncidents();
        assertEquals(1, incidents.size());
        assertEquals(incident, incidents.get(0));
    }

    @Test
    public void testFireIncidentManagerGetIncidentsByLocation() {
        FireIncident anotherIncident = new FireIncident("Busan", "Medium", "2025-02-12");
        manager.addIncident(incident);
        manager.addIncident(anotherIncident);

        List<FireIncident> seoulIncidents = manager.getIncidentsByLocation("Seoul");
        assertEquals(1, seoulIncidents.size());
        assertEquals(incident, seoulIncidents.get(0));

        List<FireIncident> busanIncidents = manager.getIncidentsByLocation("Busan");
        assertEquals(1, busanIncidents.size());
        assertEquals(anotherIncident, busanIncidents.get(0));
    }
}
