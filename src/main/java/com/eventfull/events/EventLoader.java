package com.eventfull.events;

import java.io.File;
import java.util.UUID;

import org.bukkit.configuration.file.YamlConfiguration;

import com.eventfull.Eventfull;

/*
 * Loads saved events from disk on startup
 */
public class EventLoader {

    /*
     * Load all saved events
     */
    public static void loadEvents() {

        File folder =
                new File(
                        Eventfull.getInstance().getDataFolder(),
                        "events");

        if (!folder.exists())
            return;

        File[] files = folder.listFiles();

        if (files == null)
            return;

        for (File file : files) {

            if (!file.getName().endsWith(".yml"))
                continue;

            YamlConfiguration config =
                    YamlConfiguration.loadConfiguration(file);

            /*
             * Rebuild event
             */
            String name =
                    config.getString("name");

            String type =
                    config.getString("type");

            String host =
                    config.getString("host");

            BaseEvent event =
                    new BaseEvent(
                            name,
                            EventType.valueOf(type),
                            UUID.fromString(host));

            event.setMaxPlayers(
                    config.getInt("max-players"));

            event.setRollbackEnabled(
                    config.getBoolean("rollback-enabled"));

            /*
             * Register into memory
             */
            EventManager.registerEvent(event);
        }

        Eventfull.getInstance().getLogger()
                .info("Loaded " + EventManager.getEvents().size() + " events.");
    }
}