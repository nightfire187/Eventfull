package com.eventfull.events;

import java.io.File;
import java.io.IOException;
import java.util.UUID;

import org.bukkit.configuration.file.YamlConfiguration;

import com.eventfull.Eventfull;

/*
 * Handles event file saving/loading
 */
public class EventFileManager {

    /*
     * Save event to file
     */
	/*
	 * Save event to file
	 */
	public static void saveEvent(BaseEvent event) {

	    /*
	     * Event file
	     */
	    File file = new File(
	            Eventfull.getInstance().getDataFolder(),
	            "events/" + event.getEventName() + ".yml");

	    /*
	     * Create YAML config
	     */
	    YamlConfiguration config =
	            new YamlConfiguration();

	    /*
	     * Save basic data
	     */
	    config.set(
	            "name",
	            event.getEventName());

	    config.set(
	            "type",
	            event.getType().name());

	    config.set(
	            "host",
	            event.getHost().toString());

	    config.set(
	            "max-players",
	            event.getMaxPlayers());

	    config.set(
	            "rollback-enabled",
	            event.isRollbackEnabled());

	    /*
	     * Save lobby spawn
	     */
	    if (event.getLobbySpawn() != null) {

	        config.set(
	                "lobby-spawn",
	                event.getLobbySpawn());
	    }

	    /*
	     * Save spectator spawn
	     */
	    if (event.getSpectatorSpawn() != null) {

	        config.set(
	                "spectator-spawn",
	                event.getSpectatorSpawn());
	    }

	    /*
	     * Save file
	     */
	    try {

	        config.save(file);

	    } catch (IOException e) {

	        e.printStackTrace();
	    }
	}
	
	public static void loadAllEvents() {

	    File folder = new File(
	            Eventfull.getInstance().getDataFolder(),
	            "events");

	    if (!folder.exists())
	        return;

	    File[] files = folder.listFiles();
	    if (files == null)
	        return;

	    for (File file : files) {

	        YamlConfiguration config = YamlConfiguration.loadConfiguration(file);

	        String name = config.getString("name");
	        if (name == null)
	            continue;

	        EventType type = EventType.valueOf(config.getString("type"));

	        BaseEvent event = new BaseEvent(
	                name,
	                type,
	                UUID.fromString(config.getString("host"))
	        );

	        EventManager.registerEvent(event);
	    }
	}
}