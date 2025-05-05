package model.model;

import static org.junit.Assert.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import model.FireDepartment;
import model.FireIncident;


public class FireDepartmentTest {
    private FireDepartment department;
    private FireIncident incident1;
    private FireIncident incident2;

    @BeforeEach
    public void setUp() {
        department = new FireDepartment("Central Fire Department");
        incident1 = new FireIncident("New York", "High", "2025-02-11");
        incident2 = new FireIncident("Los Angeles", "Medium", "2025-02-12");
    }

    @Test
    public void testFireDepartmentCreation() {
        assertEquals("Central Fire Department", department.getName());
        assertTrue(department.getIncidentsRespondedTo().isEmpty());
    }

    @Test
    public void testRespondToIncident() {
        department.respondToIncident(incident1);
        assertEquals(1, department.getIncidentsRespondedTo().size());
        assertEquals(incident1, department.getIncidentsRespondedTo().get(0));
        assertEquals(department, incident1.getRespondingDepartment());

        department.respondToIncident(incident2);
        assertEquals(2, department.getIncidentsRespondedTo().size());
        assertEquals(incident2, department.getIncidentsRespondedTo().get(1));
        assertEquals(department, incident2.getRespondingDepartment());
    }
}
