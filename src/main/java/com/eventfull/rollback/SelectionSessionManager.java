package com.eventfull.rollback;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/*
 * Tracks why players are selecting regions
 */
public class SelectionSessionManager {

    /*
     * Active modes
     */
    private static final Map<UUID,
            SelectionMode> modes =
            new HashMap<>();

    /*
     * Set mode
     */
    public static void setMode(
            UUID uuid,
            SelectionMode mode) {

        modes.put(uuid, mode);
    }

    /*
     * Get mode
     */
    public static SelectionMode getMode(
            UUID uuid) {

        return modes.getOrDefault(
                uuid,
                SelectionMode.NONE);
    }

    /*
     * Clear mode
     */
    public static void clearMode(
            UUID uuid) {

        modes.remove(uuid);
    }
}