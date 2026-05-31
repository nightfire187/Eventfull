package com.eventfull.rollback;

import com.eventfull.events.BaseEvent;

public class EventRollbackManager {

    /*
     * Save arena snapshot
     */
    public static void createSnapshot(
            BaseEvent event) {

        if (event.getArenaRegion() == null)
            return;

        /*
         * Snapshot ID
         */
        String snapshotId =
                "event_"
                + event.getEventId();

        /*
         * Save snapshot
         */
        RegionSerializer.saveRegion(
                snapshotId,
                event.getArenaRegion());

        /*
         * Store snapshot ID
         */
        event.setSnapshotId(snapshotId);
    }

    /*
     * Restore snapshot
     */
    /*
     * Restore snapshot
     */
    public static void restoreSnapshot(
            BaseEvent event) {

        if (event.getSnapshotId() == null)
            return;

        if (event.getArenaRegion() == null)
            return;

        RegionSerializer.restoreRegion(
                event.getSnapshotId(),
                event.getArenaRegion());
    }
}