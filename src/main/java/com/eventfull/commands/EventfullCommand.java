package com.eventfull.commands;

import org.bukkit.ChatColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;

import org.bukkit.entity.Player;

import com.eventfull.Eventfull;
import com.eventfull.gui.MainGUI;
import com.eventfull.events.BaseEvent;
import com.eventfull.events.EventManager;
import com.eventfull.events.EventType;
import com.eventfull.events.EventFileManager;
import com.eventfull.events.EventJoinManager;
import com.eventfull.inventory.InventoryManager;
import com.eventfull.inventory.StickStickManager;
import com.eventfull.rollback.RegionManager;
import com.eventfull.rollback.RegionSerializer;
import com.eventfull.rollback.RegionSnapshotTask;
import com.eventfull.rollback.RegionWriter;
import com.eventfull.rollback.RegionRestorer;
import com.eventfull.rollback.RegionScanJob;
import com.eventfull.rollback.RegionScanManager;
import com.eventfull.rollback.RegionScanner;
import com.eventfull.rollback.RegionSelection;
/*

* Main command class
  */
  public class EventfullCommand implements CommandExecutor {

  @Override
  public boolean onCommand(CommandSender sender,
  Command command,
  String label,
  String[] args) {
	  
	if (args.length == 0) {

		  MainGUI.open((Player) sender);

		  return true;
	}

   /*
    * Only players can use GUI
    */
   if (!(sender instanceof Player player)) {

       sender.sendMessage("Players only.");
       return true;
   }
   
   if (args.length > 0) {

	    /*
	     * Create test event
	     */
	    if (args[0].equalsIgnoreCase("create")) {

	        BaseEvent event =
	                new BaseEvent(
	                        "testevent",
	                        EventType.PVP,
	                        player.getUniqueId());

	        /*
	         * Register active event
	         */
	        EventManager.registerEvent(event);

	        /*
	         * Save event
	         */
	        EventFileManager.saveEvent(event);

	        player.sendMessage(ChatColor.GREEN +
	                "Test event created!");

	        return true;
	    }
	}

   /*
    * Reload command
    */
   if (args.length > 0) {

       if (args[0].equalsIgnoreCase("reload")) {

           if (!player.hasPermission("eventfull.admin")) {

               player.sendMessage(ChatColor.RED + "No permission.");
               return true;
           }

           Eventfull.getInstance()
                   .getConfigManager()
                   .reload();

           player.sendMessage(ChatColor.GREEN +
                   "Eventfull reloaded.");

           return true;
       }
   }
   
   /*
    * Save inventory test
    */
   if (args[0].equalsIgnoreCase("saveinv")) {

       InventoryManager.saveInventory(player);

       player.sendMessage(ChatColor.GREEN +
               "Inventory saved.");

       return true;
   }

   /*
    * Clear inventory test
    */
   if (args[0].equalsIgnoreCase("clearinv")) {

       InventoryManager.clearInventory(player);

       player.sendMessage(ChatColor.RED +
               "Inventory cleared.");

       return true;
   }

   /*
    * Restore inventory test
    */
   if (args[0].equalsIgnoreCase("restoreinv")) {

       InventoryManager.restoreInventory(player);

       player.sendMessage(ChatColor.GREEN +
               "Inventory restored.");

       return true;
   }
   /*
    * Give setup stick
    */
   if (args[0].equalsIgnoreCase("stick")) {

       StickStickManager.giveStick(player);

       player.sendMessage(ChatColor.GREEN +
               "You received the setup stick.");

       return true;
   }

   /*
    * Remove setup stick
    */
   if (args[0].equalsIgnoreCase("removestick")) {

       StickStickManager.removeStick(player);

       player.sendMessage(ChatColor.RED +
               "Setup sticks removed.");

       return true;
   }
   
   /*
    * Save selected region
    */
   if (args[0].equalsIgnoreCase("saveregion")) {

	    RegionSelection selection =
	            RegionManager.getSelection(player.getUniqueId());

	    if (!selection.isComplete()) {
	        player.sendMessage("§cSelection incomplete.");
	        return true;
	    }

	    int minX = Math.min(
	            selection.getPos1().getBlockX(),
	            selection.getPos2().getBlockX());

	    int maxX = Math.max(
	            selection.getPos1().getBlockX(),
	            selection.getPos2().getBlockX());

	    int minY = Math.min(
	            selection.getPos1().getBlockY(),
	            selection.getPos2().getBlockY());

	    int maxY = Math.max(
	            selection.getPos1().getBlockY(),
	            selection.getPos2().getBlockY());

	    int minZ = Math.min(
	            selection.getPos1().getBlockZ(),
	            selection.getPos2().getBlockZ());

	    int maxZ = Math.max(
	            selection.getPos1().getBlockZ(),
	            selection.getPos2().getBlockZ());

	    RegionScanJob job = new RegionScanJob(
	            "testregion",
	            player.getWorld(),
	            minX, maxX,
	            minY, maxY,
	            minZ, maxZ
	    );

	    RegionScanManager.start(job);

	    player.sendMessage("§aRegion scan started (lag-safe mode).");

	    return true;
	}

   /*
    * Restore region
    */
   if (args[0].equalsIgnoreCase("restoreregion")) {

       RegionRestorer.restoreRegion(
               "testregion",
               player.getWorld());

       player.sendMessage(
               ChatColor.GREEN +
               "Region restored.");

       return true;
   }
   if (args[0].equalsIgnoreCase("join")) {

	    if (args.length < 2) {
	        player.sendMessage("/eventfull join <event>");
	        return true;
	    }

	    BaseEvent event =
	            EventManager.getEventByName(args[1]);

	    if (event == null) {

	        player.sendMessage(
	                ChatColor.RED
	                + "Event not found.");

	        return true;
	    }

	    EventJoinManager.joinEvent(
	            player,
	            event);

	    return true;
	}
   if (args[0].equalsIgnoreCase("start")) {

	    if (args.length < 2) {

	        player.sendMessage(
	                "§cUsage: /eventfull start <event>");

	        return true;
	    }

	    BaseEvent event =
	            EventManager.getEventByName(args[1]);

	    if (event == null) {

	        player.sendMessage(
	                "§cEvent not found.");

	        return true;
	    }

	    if (!event.canStart()) {

	        player.sendMessage("§cEvent cannot start (missing setup or already running).");
	        return true;
	    }

	    event.start();

	    player.sendMessage(
	            "§aEvent started.");

	    return true;
	}
   if (args[0].equalsIgnoreCase("finish")) {

	    if (args.length < 2) {

	        player.sendMessage(
	                "§cUsage: /eventfull finish <event>");

	        return true;
	    }

	    BaseEvent event =
	            EventManager.getEventByName(args[1]);

	    if (event == null) {

	        player.sendMessage(
	                "§cEvent not found.");

	        return true;
	    }

	    if (!event.canFinish()) {

	        player.sendMessage("§cEvent is not running.");
	        return true;
	    }

	    event.finish();

	    player.sendMessage(
	            "§aEvent finished.");

	    return true;
	}

   /*
    * Open main GUI
    */
   MainGUI.open(player);

   return true;

  }
  }
