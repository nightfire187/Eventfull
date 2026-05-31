package com.eventfull.listeners;

import org.bukkit.ChatColor;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerJoinEvent;

import com.eventfull.inventory.InventoryManager;

/*
 * Handles player events
 */
public class PlayerListener implements Listener {

    /*
     * Restore pending inventories
     * after crashes/disconnects
     */
    @EventHandler
    public void onJoin(PlayerJoinEvent event) {

        /*
         * Check pending inventory
         */
        if (InventoryManager.hasPendingInventory(
                event.getPlayer().getUniqueId())) {

            /*
             * Restore inventory
             */
            InventoryManager.restoreInventory(
                    event.getPlayer());

            event.getPlayer().sendMessage(
                    ChatColor.GREEN +
                    "Your event inventory was restored.");
        }
    }
}
