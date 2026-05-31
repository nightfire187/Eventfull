package com.eventfull.events;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

import org.bukkit.entity.Player;

/*
 * Manages event setup sessions per player
 */
public class SetupSessionManager {

    /*
     * Active setup sessions
     */
    private static final Map<UUID, EventSetupSession> sessions =
            new HashMap<>();

    /*
     * Create a new setup session
     */
    public static void createSession(
            UUID uuid,
            BaseEvent event) {

        sessions.put(
                uuid,
                new EventSetupSession(event));
    }

    /*
     * Get a setup session
     */
    public static EventSetupSession getSession(
            UUID uuid) {

        return sessions.get(uuid);
    }

    /*
     * Remove a setup session
     */
    
    /*
     * Check if player has session
     */
    public static boolean hasSession(
            UUID uuid) {

        return sessions.containsKey(uuid);
    }
    
    public static void removeSession(UUID uuid) {

        sessions.remove(uuid);
    }
}
