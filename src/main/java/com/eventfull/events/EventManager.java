package com.eventfull.events;

import java.util.Collection;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/*
 * Handles all active events
 */
public class EventManager {

    /*
     * Active events
     * Key = eventName (simple for now)
     */
	private static final Map<UUID, BaseEvent> activeEvents = new HashMap<>();

    /*
     * Register event
     */
	public static void registerEvent(BaseEvent event) {
	    activeEvents.put(event.getEventId(), event);
	}

    /*
     * Remove event
     */
    public static void removeEvent(UUID eventID) {

        activeEvents.remove(eventID);
    }

    /*
     * Get event by name
     */
    public static BaseEvent getEventByName(String name) {

        for (BaseEvent event : activeEvents.values()) {

            if (event.getEventName().equalsIgnoreCase(name)) {
                return event;
            }
        }

        return null;
    }
    

    /*
     * Get all events
     */
    public static Collection<BaseEvent> getEvents() {

        return activeEvents.values();
    }
    
}