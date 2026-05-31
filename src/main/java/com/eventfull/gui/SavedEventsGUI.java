package com.eventfull.gui;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;

import com.eventfull.events.BaseEvent;
import com.eventfull.events.EventManager;

public class SavedEventsGUI {

    public static void open(Player player) {

        Inventory gui = Bukkit.createInventory(
                null,
                54,
                ChatColor.DARK_AQUA + "Saved Events"
        );

        int slot = 0;

        for (BaseEvent event : EventManager.getEvents()) {
        	player.sendMessage(
        	        "Events in manager: "
        	        + EventManager.getEvents().size());

            gui.setItem(slot++,
                    GUIUtils.createItem(
                            Material.CHEST,
                            ChatColor.GREEN + event.getEventName(),
                            java.util.Arrays.asList(
                                    ChatColor.YELLOW + "Click to manage"
                            )
                    )
            );

            if (slot >= 54) break;
        }

        player.openInventory(gui);
    }
}