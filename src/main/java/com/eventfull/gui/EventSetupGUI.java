package com.eventfull.gui;

import java.util.Arrays;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Material;

import org.bukkit.entity.Player;

import org.bukkit.inventory.Inventory;

import com.eventfull.events.BaseEvent;

/*
 * Main event setup GUI
 */
public class EventSetupGUI {

    /*
     * Open setup GUI
     */
    public static void open(
            Player player,
            BaseEvent event) {

        Inventory gui =
                Bukkit.createInventory(
                        null,
                        54,
                        ChatColor.DARK_BLUE
                                + "Setup: "
                                + event.getEventName());

        /*
         * Arena settings
         */
        gui.setItem(
                10,
                GUIUtils.createItem(
                        Material.GRASS_BLOCK,
                        "&aArena Region",
                        Arrays.asList(
                        		event.getArenaRegion() == null
                                ? "&cNot Set"
                                : "&aRegion Selected")));

        /*
         * Lobby spawn
         */
        gui.setItem(
                12,
                GUIUtils.createItem(
                        Material.COMPASS,
                        "&bLobby Spawn",
                        Arrays.asList(
                                event.getLobbySpawn() == null
                                ? "&cNot Set"
                                : "&aLobby Set")));

        /*
         * Spectator spawn
         */
        gui.setItem(
                14,
                GUIUtils.createItem(
                        Material.ENDER_EYE,
                        "&dSpectator Spawn",
                        Arrays.asList(
                                event.getSpectatorSpawn() == null
                                ? "&cNot Set"
                                : "&aSpectator Set")));

        /*
         * Rollback toggle
         */
        gui.setItem(
                16,
                GUIUtils.createItem(
                        Material.OBSIDIAN,
                        "&5Rollback: "
                                + (event.isRollbackEnabled()
                                ? "&aON"
                                : "&cOFF"),
                        Arrays.asList(
                                "&7Toggle rollback")));

        /*
         * Save event
         */
        gui.setItem(
                49,
                GUIUtils.createItem(
                        Material.EMERALD_BLOCK,
                        "&aSave Event",
                        Arrays.asList(
                                "&7Save configuration")));

        player.openInventory(gui);
    }
}