package com.eventfull.events;

/*
 * Stores temporary event setup data for a player
 */
public class EventSetupSession {

    private final BaseEvent event;

    public EventSetupSession(BaseEvent event) {
        this.event = event;
    }

    public BaseEvent getEvent() {
        return event;
    }
}
