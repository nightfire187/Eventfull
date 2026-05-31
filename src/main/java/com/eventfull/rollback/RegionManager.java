package com.eventfull.rollback;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

/*
 * Stores region selections per player
 */
public class RegionManager {

    private static final Map<UUID, RegionSelection> selections =
            new HashMap<>();

    public static RegionSelection getSelection(UUID uuid) {
        return selections.computeIfAbsent(uuid, k -> new RegionSelection());
    }
    
    /*
     * Clear player selection
     */
    public static void clearSelection(UUID uuid) {

        selections.remove(uuid);
    }
}