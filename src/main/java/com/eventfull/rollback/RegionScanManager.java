package com.eventfull.rollback;

import java.util.HashMap;
import java.util.Map;

import org.bukkit.Bukkit;

import com.eventfull.Eventfull;

/*
 * Manages active scan jobs
 */
public class RegionScanManager {

    private static final Map<String, RegionScanJob> jobs = new HashMap<>();

    /*
     * Start scan
     */
    public static void start(RegionScanJob job) {

        jobs.put(job.getName(), job);

        Bukkit.getScheduler().runTaskTimer(
                Eventfull.getInstance(),
                () -> {

                    job.tick(500); // BUDGET PER TICK

                    if (job.isFinished()) {

                        jobs.remove(job.getName());

                        RegionWriter.write(
                                new RegionSnapshotTask(
                                        job.getName(),
                                        job.getSnapshots()));
                    }

                },
                1L,
                1L
        );
    }
}
