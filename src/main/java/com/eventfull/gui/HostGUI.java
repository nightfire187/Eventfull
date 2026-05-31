package com.eventfull.gui;

import java.util.Arrays;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Material;

import org.bukkit.entity.Player;

import org.bukkit.inventory.Inventory;

/*
 * Host event GUI
 */
public class HostGUI {

    /*
     * Open host GUI
     */
    public static void open(Player player) {

        Inventory gui =
                Bukkit.createInventory(
                        null,
                        27,
                        ChatColor.DARK_GREEN
                                + "Host Events");

        /*
         * Create event button
         */
        gui.setItem(
                11,
                GUIUtils.createItem(
                        Material.ANVIL,
                        "&aCreate Event",
                        Arrays.asList(
                                "&7Create a new event")));

        /*
         * Saved events button
         */
        gui.setItem(
                15,
                GUIUtils.createItem(
                        Material.CHEST,
                        "&bSaved Events",
                        Arrays.asList(
                                "&7View saved events")));

        /*
         * Open GUI
         */
        player.openInventory(gui);
    }
}
