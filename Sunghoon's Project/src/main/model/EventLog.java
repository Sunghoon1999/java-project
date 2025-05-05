package model;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

// Represents a global log of events using the Singleton pattern
public class EventLog implements Iterable<Event> {
    private static EventLog theLog;
    private Collection<Event> events;

    // REQUIRES: none
    // MODIFIES: this
    // EFFECTS: constructs a new empty EventLog (only once, due to singleton)
    private EventLog() {
        events = new ArrayList<>();
    }

    // REQUIRES: none
    // MODIFIES: none
    // EFFECTS: returns the singleton instance of EventLog
    public static EventLog getInstance() {
        if (theLog == null) {
            theLog = new EventLog();
        }
        return theLog;
    }

    // REQUIRES: e is not null
    // MODIFIES: this
    // EFFECTS: adds the given event to the log
    public void logEvent(Event e) {
        events.add(e);
    }

    // REQUIRES: none
    // MODIFIES: this
    // EFFECTS: clears the log and logs the "Event log cleared." event
    public void clear() {
        events.clear();
        logEvent(new Event("Event log cleared."));
    }

    // REQUIRES: none
    // MODIFIES: none
    // EFFECTS: returns an iterator over the events in this log
    @Override
    public Iterator<Event> iterator() {
        return events.iterator();
    }
}
