package com.eventfull.rollback;

import java.io.File;

import org.bukkit.Bukkit;
import org.bukkit.configuration.file.YamlConfiguration;

import com.eventfull.Eventfull;

/*
 * ONLY handles file writing (async safe)
 */
public class RegionWriter {

    public static void write(RegionSnapshotTask task) {

        Bukkit.getScheduler().runTaskAsynchronously(
                Eventfull.getInstance(),
                () -> {

            try {

                File file = new File(
                        Eventfull.getInstance().getDataFolder(),
                        "rollback/saved_regions/" + task.getName() + ".yml");

                YamlConfiguration config = new YamlConfiguration();

                int i = 0;

                for (BlockSnapshot b : task.getBlocks()) {

                    config.set("b." + i + ".x", b.getX());
                    config.set("b." + i + ".y", b.getY());
                    config.set("b." + i + ".z", b.getZ());

                    config.set("b." + i + ".mat", b.getMaterial().name());
                    config.set("b." + i + ".data", b.getBlockData());

                    if (b.getInventoryContents() != null) {
                        config.set("b." + i + ".inv", b.getInventoryContents());
                    }

                    i++;
                }

                config.save(file);

                Bukkit.getLogger().info("[Eventfull] Region saved: " + task.getName());

            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }
}