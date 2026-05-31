package com.eventfull;

import org.bukkit.plugin.java.JavaPlugin;

import com.eventfull.commands.EventfullCommand;
import com.eventfull.config.ConfigManager;
import com.eventfull.data.DataFolderManager;
import com.eventfull.events.EventFileManager;
import com.eventfull.events.EventLoader;
import com.eventfull.events.EventManager;
import com.eventfull.gui.GUIListener;
import com.eventfull.listeners.PlayerListener;
import com.eventfull.rollback.RegionListener;
import org.bukkit.NamespacedKey;


/*

* Main plugin class
* This is the first class loaded by Paper
  */
  public class Eventfull extends JavaPlugin {
	  /*
	   * Selection tool key
	   */
	  private static NamespacedKey selectionToolKey;

  /*

  * Static plugin instance
  * Allows access from anywhere
    */
    private static Eventfull instance;
    
    private static EventManager eventManager;

  /*

  * Config manager
    */
    private ConfigManager configManager;

    @Override
    public void onEnable() {

        instance = this;

        DataFolderManager.setupFolders();
        
        EventFileManager.loadAllEvents();

        configManager = new ConfigManager(this);
        
        EventLoader.loadEvents();

        selectionToolKey = new NamespacedKey(this, "selection_tool");

        getCommand("eventfull").setExecutor(new EventfullCommand());

        getServer().getPluginManager().registerEvents(new PlayerListener(), this);
        getServer().getPluginManager().registerEvents(new GUIListener(), this);
        getServer().getPluginManager().registerEvents(new RegionListener(), this);

        getLogger().info("Eventfull enabled!");
    }

  @Override
  public void onDisable() {

   /*
    * Save all active event data safely
    * VERY IMPORTANT for crash protection
    */

   getLogger().info("Eventfull disabled!");

  }
  
  public static NamespacedKey getSelectionToolKey() {

	    return selectionToolKey;
	}

  /*

  * Get plugin instance
    */
    public static Eventfull getInstance() {
    return instance;
    }

  /*

  * Get config manager
    */
    public ConfigManager getConfigManager() {
    return configManager;
    }
    
    public static EventManager getEventManager() {
        return eventManager;
    }
    }
