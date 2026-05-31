package com.eventfull.config;

import java.io.File;

import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;

import com.eventfull.Eventfull;

/*

* Handles all config files
  */
  public class ConfigManager {

  private final Eventfull plugin;

  private File coreFile;
  private FileConfiguration coreConfig;

  public ConfigManager(Eventfull plugin) {

   this.plugin = plugin;

   loadCoreConfig();

  }

  /*

  * Load core config
    */
    private void loadCoreConfig() {

    coreFile = new File(plugin.getDataFolder(),
    "configs/core/core-config.yml");

    /*

    * Create default config
      */
      if (!coreFile.exists()) {

      coreFile.getParentFile().mkdirs();

      plugin.saveResource("config.yml", false);
      }

    coreConfig = YamlConfiguration.loadConfiguration(coreFile);
    }

  /*

  * Reload configs
    */
    public void reload() {

    coreConfig = YamlConfiguration.loadConfiguration(coreFile);
    }

  public FileConfiguration getCoreConfig() {
  return coreConfig;
  }
  }
