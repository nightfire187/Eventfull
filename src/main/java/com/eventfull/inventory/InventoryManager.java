package com.eventfull.inventory;

import java.io.File;
import java.io.IOException;
import java.util.UUID;

import org.bukkit.Bukkit;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;

import com.eventfull.Eventfull;

/*
 * Handles inventory saving/restoring
 */
public class InventoryManager {

    /*
     * Save player inventory
     */
    public static void saveInventory(Player player) {

        /*
         * Player file
         */
        File file = new File(
                Eventfull.getInstance().getDataFolder(),
                "inventories/active/"
                        + player.getUniqueId() + ".yml");

        /*
         * Config
         */
        YamlConfiguration config =
                new YamlConfiguration();

        /*
         * Save inventory
         */
        config.set("inventory",
                player.getInventory().getContents());

        /*
         * Save armor
         */
        config.set("armor",
                player.getInventory().getArmorContents());

        /*
         * Save offhand
         */
        config.set("offhand",
                player.getInventory().getItemInOffHand());

        /*
         * Save XP
         */
        config.set("xp", player.getExp());

        config.set("level", player.getLevel());

        /*
         * Save health
         */
        config.set("health", player.getHealth());

        /*
         * Save food
         */
        config.set("food", player.getFoodLevel());

        /*
         * IMPORTANT:
         * Save async to prevent TPS lag
         */
        Bukkit.getScheduler().runTaskAsynchronously(
                Eventfull.getInstance(),
                () -> {

                    try {

                        config.save(file);

                    } catch (IOException e) {

                        e.printStackTrace();
                    }
                });
    }

    /*
     * Restore player inventory
     */
    public static void restoreInventory(Player player) {

        File file = new File(
                Eventfull.getInstance().getDataFolder(),
                "inventories/active/"
                        + player.getUniqueId() + ".yml");

        /*
         * No inventory file
         */
        if (!file.exists())
            return;

        /*
         * Load config
         */
        YamlConfiguration config =
                YamlConfiguration.loadConfiguration(file);

        /*
         * Restore inventory
         */
        ItemStack[] contents =
                ((java.util.List<ItemStack>)
                        config.get("inventory"))
                        .toArray(new ItemStack[0]);

        player.getInventory()
                .setContents(contents);

        /*
         * Restore armor
         */
        ItemStack[] armor =
                ((java.util.List<ItemStack>)
                        config.get("armor"))
                        .toArray(new ItemStack[0]);

        player.getInventory()
                .setArmorContents(armor);

        /*
         * Restore offhand
         */
        player.getInventory().setItemInOffHand(
                config.getItemStack("offhand"));

        /*
         * Restore XP
         */
        player.setExp(
                (float) config.getDouble("xp"));

        player.setLevel(
                config.getInt("level"));

        /*
         * Restore health
         */
        player.setHealth(
                config.getDouble("health"));

        /*
         * Restore food
         */
        player.setFoodLevel(
                config.getInt("food"));

        /*
         * Delete file after successful restore
         */
        file.delete();
    }

    /*
     * Clear player inventory
     */
    public static void clearInventory(Player player) {

        player.getInventory().clear();

        player.getInventory().setArmorContents(null);

        player.getInventory().setItemInOffHand(null);
    }

    /*
     * Check if player has pending inventory
     */
    public static boolean hasPendingInventory(UUID uuid) {

        File file = new File(
                Eventfull.getInstance().getDataFolder(),
                "inventories/active/"
                        + uuid + ".yml");

        return file.exists();
    }
}
