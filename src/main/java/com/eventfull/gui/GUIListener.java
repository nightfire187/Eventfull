package com.eventfull.gui;

import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;

import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;

import org.bukkit.event.inventory.InventoryClickEvent;

import com.eventfull.events.BaseEvent;
import com.eventfull.events.EventFileManager;
import com.eventfull.events.EventManager;
import com.eventfull.events.EventType;
import com.eventfull.events.SetupSessionManager;

import com.eventfull.inventory.StickStickManager;
import com.eventfull.rollback.RegionManager;
import com.eventfull.rollback.SelectionMode;
import com.eventfull.rollback.SelectionSessionManager;

/*
 * Handles GUI clicking
 */
public class GUIListener implements Listener {

    @EventHandler
    public void onClick(InventoryClickEvent event) {

        /*
         * Ignore null item
         */
        if (event.getCurrentItem() == null)
            return;

        Player player =
                (Player) event.getWhoClicked();

        /*
         * Remove color from title
         */
        String title =
                ChatColor.stripColor(
                        event.getView().getTitle());

        /*
         * MAIN GUI
         */
        if (title.equalsIgnoreCase("Eventfull")) {

            event.setCancelled(true);

            switch (event.getCurrentItem().getType()) {

                case DIAMOND_SWORD -> {

                    HostGUI.open(player);
                }

                case EMERALD -> {

                    player.sendMessage(
                            ChatColor.YELLOW
                            + "Join GUI soon.");
                }

                default -> {
                }
            }
        }

        /*
         * HOST GUI
         */
        if (title.equalsIgnoreCase("Host Events")) {

            event.setCancelled(true);

            switch (event.getCurrentItem().getType()) {

                case ANVIL -> {
                	BaseEvent newEvent =
                	        new BaseEvent(
                	                "Event-" + System.currentTimeMillis(),
                	                EventType.PVP,
                	                player.getUniqueId());
                    
                    EventManager.registerEvent(newEvent);

                    SetupSessionManager.createSession(
                            player.getUniqueId(),
                            newEvent);

                    EventSetupGUI.open(player, newEvent);

                    player.sendMessage(ChatColor.GREEN + "Event setup started.");
                }

                case CHEST -> {
                    SavedEventsGUI.open(player);
                }

                default -> {}
            }
        }
        
        /*
         * EVENT SETUP GUI
         */
        if (title.startsWith("Setup:")) {

            event.setCancelled(true);

            if (event.getCurrentItem() == null)
                return;

            /*
             * Arena region setup
             */
            if (event.getCurrentItem().getType() == Material.GRASS_BLOCK) {

                SelectionSessionManager.setMode(
                        player.getUniqueId(),
                        SelectionMode.EVENT_ARENA);

                RegionManager.clearSelection(player.getUniqueId());

                StickStickManager.giveStick(player);

                player.closeInventory();

                player.sendMessage(ChatColor.GREEN + "Select arena region.");
            }
            /*
             * Lobby spawn setup
             */
            if (event.getCurrentItem().getType()
                    == Material.COMPASS) {

                var setup =
                        SetupSessionManager.getSession(
                                player.getUniqueId());

                if (setup == null)
                    return;

                setup.getEvent().setLobbySpawn(
                        player.getLocation());

                player.sendMessage(
                        ChatColor.GREEN
                        + "Lobby spawn set.");

                EventSetupGUI.open(
                        player,
                        setup.getEvent());
            }
            /*
             * Spectator spawn setup
             */
            if (event.getCurrentItem().getType()
                    == Material.ENDER_EYE) {

                var setup =
                        SetupSessionManager.getSession(
                                player.getUniqueId());

                if (setup == null)
                    return;

                setup.getEvent().setSpectatorSpawn(
                        player.getLocation());

                player.sendMessage(
                        ChatColor.GREEN
                        + "Spectator spawn set.");

                EventSetupGUI.open(
                        player,
                        setup.getEvent());
            }

            /*
             * Save event button
             */
            if (event.getCurrentItem().getType() == Material.EMERALD_BLOCK) {

                var setup = SetupSessionManager.getSession(player.getUniqueId());

                if (setup == null) {
                    player.sendMessage(ChatColor.RED + "Setup session missing.");
                    return;
                }

                EventFileManager.saveEvent(setup.getEvent());

                StickStickManager.removeStick(player);

                SetupSessionManager.removeSession(player.getUniqueId());

                player.closeInventory();

                player.sendMessage(ChatColor.GREEN + "Event saved successfully.");
            }
        }

        /*
         * SAVED EVENTS GUI (MUST BE OUTSIDE)
         */
        if (title.equalsIgnoreCase("Saved Events")) {

            event.setCancelled(true);

            if (event.getCurrentItem() == null
                    || event.getCurrentItem().getItemMeta() == null)
                return;

            String eventName =
                    ChatColor.stripColor(
                            event.getCurrentItem()
                                    .getItemMeta()
                                    .getDisplayName());

            BaseEvent selected =
                    EventManager.getEventByName(eventName);

            if (selected == null) {
                player.sendMessage(ChatColor.RED + "Event not found.");
                return;
            }

            SavedEventActionGUI.open(player, selected);
        }
        
        
            
            if (title.startsWith("Event:")) {

                event.setCancelled(true);

                if (event.getCurrentItem() == null)
                    return;

                Material type = event.getCurrentItem().getType();

                String eventName =
                        ChatColor.stripColor(title.replace("Event: ", ""));

                BaseEvent selected =
                        EventManager.getEventByName(eventName);

                if (selected == null) {
                    player.sendMessage(ChatColor.RED + "Event not found.");
                    return;
                }

                switch (type) {

                    case LIME_WOOL -> {
                        selected.start();
                        player.sendMessage(ChatColor.GREEN + "Event started!");
                    }

                    case BARRIER -> {
                    	EventManager.removeEvent(
                    	        selected.getEventId());
                        player.sendMessage(ChatColor.RED + "Event deleted.");
                        player.closeInventory();
                    }
                    
                    case RED_WOOL -> {
                        selected.finish();
                        player.sendMessage(ChatColor.RED+ "Event finished.");
                    }

                    case COMPASS -> {
                        EventSetupGUI.open(player, selected);
                    }

                    default -> {}
                }
            }
            
    }
}