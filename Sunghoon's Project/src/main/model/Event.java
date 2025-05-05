package model;

import java.util.Calendar;
import java.util.Date;

// Represents a model-level event with a timestamp and description.
public class Event {
    private static final int HASH_CONSTANT = 13;
    private Date dateLogged;
    private String description;

    // REQUIRES: description is not null
    // MODIFIES: this
    // EFFECTS: constructs an Event with the given description and current timestamp
    public Event(String description) {
        dateLogged = Calendar.getInstance().getTime();
        this.description = description;
    }

    // REQUIRES: none
    // MODIFIES: none
    // EFFECTS: returns the timestamp when the event was logged
    public Date getDate() {
        return dateLogged;
    }

    // REQUIRES: none
    // MODIFIES: none
    // EFFECTS: returns the description of the event
    public String getDescription() {
        return description;
    }

    // REQUIRES: none
    // MODIFIES: none
    // EFFECTS: returns true if the given object is an Event with the same description and timestamp
    @Override
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (!(o instanceof Event)) {
            return false;
        } 
        
        Event e = (Event) o;

        return description.equals(e.description)
                && dateLogged.equals(e.dateLogged);
    }

    // REQUIRES: none
    // MODIFIES: none
    // EFFECTS: returns hash code for this event
    @Override
    public int hashCode() {
        return (HASH_CONSTANT * dateLogged.hashCode()) + description.hashCode();
    }

    // REQUIRES: none
    // MODIFIES: none
    // EFFECTS: returns string representation of the event including timestamp and description
    @Override
    public String toString() {
        return dateLogged.toString() + "\n" + description;
    }
}
