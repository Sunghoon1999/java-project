package model.persistence;

import persistence.JsonReader;
import model.FireIncident;
import model.FireIncidentManager;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

import java.io.IOException;

public class JsonReaderTest {

    // Test case for reading a valid JSON file
    @Test
    public void testReadValidFile() throws IOException {
        // Given: Set the file path for the test JSON file
        String filePath = "./data/testFile.json";  // Path to the test JSON file
        JsonReader reader = new JsonReader(filePath);

        // When: Read the FireIncidentManager from the JSON file
        FireIncidentManager manager = reader.read();  // Read data from the file

        // Then: Assert that the manager is not null and contains the correct data
        assertNotNull(manager, "Manager should not be null");
        assertEquals(1, manager.getIncidents().size(), "Should load one incident");

        // Verify the properties of the first fire incident
        FireIncident incident = manager.getIncidents().get(0);
        assertEquals("Downtown", incident.getLocation(), "Location should match");
        assertEquals("High", incident.getSeverity(), "Severity should match");
        assertEquals("Ongoing", incident.getStatus(), "Status should match");
    }

    // Test case for handling an invalid file (non-existent)
    @Test
    public void testReadInvalidFile() {
        // Given: Set the file path for a non-existent JSON file
        String filePath = "./data/nonExistentFile.json";  // Path to a non-existent file
        JsonReader reader = new JsonReader(filePath);

        // When & Then: Assert that an exception is thrown when reading a non-existent file
        assertThrows(IOException.class, () -> {
            reader.read();  // Attempt to read from the non-existent file
        }, "Exception should be thrown when reading a non-existent file");
    }
}
