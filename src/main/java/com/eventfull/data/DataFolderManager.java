package com.eventfull.data;

import java.io.File;

import com.eventfull.Eventfull;

/*

* Creates all plugin folders
  */
  public class DataFolderManager {

  public static void setupFolders() {

   File pluginFolder = Eventfull.getInstance().getDataFolder();

   /*
    * Main folders
    */

   create(pluginFolder);

   create(new File(pluginFolder, "configs"));
   create(new File(pluginFolder, "configs/gui"));
   create(new File(pluginFolder, "configs/chat"));
   create(new File(pluginFolder, "configs/core"));

   create(new File(pluginFolder, "events"));
   create(new File(pluginFolder, "playerdata"));
   create(new File(pluginFolder, "inventories"));
   create(new File(pluginFolder, "rollback"));
   create(new File(pluginFolder, "rewards"));
   create(new File(pluginFolder, "kits"));
   create(new File(pluginFolder, "languages"));
   create(new File(pluginFolder, "logs"));
   create(new File(pluginFolder, "temp"));
   
   create(new File(pluginFolder, "inventories/active"));
   create(new File(pluginFolder, "inventories/pending_restore"));
   create(new File(pluginFolder, "inventories/backups"));
   
   create(new File(pluginFolder, "rollback/saved_regions"));
   create(new File(pluginFolder, "rollback/temp"));
   create(new File(pluginFolder, "rollback/backups"));

  }

  /*

  * Creates folder if missing
    */
    private static void create(File file) {

    if (!file.exists()) {
    file.mkdirs();
    }
    }
    }
