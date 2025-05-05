package model.model;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import model.FireIncident;
import model.FireIncidentManager;

import java.util.*;

public class FireIncidentManagerTest {
    private FireIncidentManager manager;
    private FireIncident incident1;
    private FireIncident incident2;

    @BeforeEach
    public void setUp() {
        manager = new FireIncidentManager();
        incident1 = new FireIncident("Seoul", "High", "2025-02-11");
        incident2 = new FireIncident("Busan", "Medium", "2025-02-12");
    }

    @Test
    public void testFireIncidentManagerCreation() {
        assertNotNull(manager.getIncidents());
        assertTrue(manager.getIncidents().isEmpty());
    }

    @Test
    public void testAddIncident() {
        manager.addIncident(incident1);
        assertEquals(1, manager.getIncidents().size());
        assertEquals(incident1, manager.getIncidents().get(0));
    }

    @Test
    public void testGetIncidentsByLocation() {
        manager.addIncident(incident1);
        manager.addIncident(incident2);

        List<FireIncident> seoulIncidents = manager.getIncidentsByLocation("Seoul");
        assertEquals(1, seoulIncidents.size());
        assertEquals(incident1, seoulIncidents.get(0));

        List<FireIncident> busanIncidents = manager.getIncidentsByLocation("Busan");
        assertEquals(1, busanIncidents.size());
        assertEquals(incident2, busanIncidents.get(0));
    }
}