package com.eventfull.gui;

import java.util.Arrays;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;

import com.eventfull.events.BaseEvent;

/*
 * Actions for a single saved event
 */
public class SavedEventActionGUI {

    public static void open(Player player, BaseEvent event) {

        Inventory gui =
                Bukkit.createInventory(
                        null,
                        27,
                        ChatColor.BLUE + "Event: " + event.getEventName());

        gui.setItem(11,
                GUIUtils.createItem(
                        Material.LIME_WOOL,
                        "&aStart Event",
                        Arrays.asList("&7Begin event")));

        gui.setItem(13,
                GUIUtils.createItem(
                        Material.BOOK,
                        "&eEdit Event",
                        Arrays.asList("&7Modify settings (coming soon)")));

        gui.setItem(15,
                GUIUtils.createItem(
                        Material.BARRIER,
                        "&cDelete Event",
                        Arrays.asList("&7Remove event")));
        gui.setItem(17,
                GUIUtils.createItem(
                        Material.RED_WOOL,
                        "&cFinish Event",
                        Arrays.asList("&7End event and restore arena")));

        player.openInventory(gui);
    }
}