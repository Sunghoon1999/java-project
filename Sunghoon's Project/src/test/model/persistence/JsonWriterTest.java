package model.persistence;

import persistence.JsonWriter;
import model.FireIncident;
import model.FireIncidentManager;
import org.json.JSONObject;
import org.junit.jupiter.api.Test;

import java.io.File;
import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

public class JsonWriterTest {

    @Test
    public void testWriteValidFile() {
        try {
            // Given: Create a new FireIncidentManager and add a test incident
            FireIncidentManager manager = new FireIncidentManager();
            manager.addIncident(new FireIncident("Downtown", "High", "2025-02-27 14:30"));
            String filePath = "./data/testFile.json";  // Set the path for the test JSON file
            JsonWriter writer = new JsonWriter(filePath);

            // When: Write the FireIncidentManager data to the file
            writer.write(manager);  // Save the data to the file

            // Then: Assert that the file has been created
            File file = new File(filePath);
            assertTrue(file.exists(), "File should be created");
            
            // Read the file content and verify that it contains incidents
            JSONObject json = new JSONObject(new String(java.nio.file.Files.readAllBytes(file.toPath())));
            assertTrue(json.getJSONArray("incidents").length() > 0, "There should be incidents in the file");

        } catch (IOException e) {
            fail("Exception should not be thrown: " + e.getMessage());
        }
    }
}
