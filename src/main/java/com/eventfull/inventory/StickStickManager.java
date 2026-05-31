package com.eventfull.inventory;

import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.NamespacedKey;
import org.bukkit.entity.Player;

import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import org.bukkit.persistence.PersistentDataType;

import com.eventfull.Eventfull;

/*
 * Handles the protected setup stick
 */
public class StickStickManager {

    /*
     * Hidden plugin key
     */
    private static final NamespacedKey STICK_KEY =
            new NamespacedKey(
                    Eventfull.getInstance(),
                    "eventfull_stick");

    /*
     * Create setup stick
     */
    public static ItemStack createStick() {

        /*
         * Create stick item
         */
        ItemStack stick =
                new ItemStack(Material.STICK);

        ItemMeta meta =
                stick.getItemMeta();

        /*
         * Display name
         */
        meta.setDisplayName(
                ChatColor.GOLD + "stick stick");

        /*
         * Hidden plugin data
         */
        meta.getPersistentDataContainer().set(
                STICK_KEY,
                PersistentDataType.STRING,
                "eventfull_setup_tool");

        /*
         * Apply meta
         */
        stick.setItemMeta(meta);

        return stick;
    }

    /*
     * Check if item is plugin stick
     */
    public static boolean isStick(ItemStack item) {

        /*
         * Null protection
         */
        if (item == null)
            return false;

        if (!item.hasItemMeta())
            return false;

        /*
         * Check hidden data
         */
        return item.getItemMeta()
                .getPersistentDataContainer()
                .has(
                        STICK_KEY,
                        PersistentDataType.STRING);
    }

    /*
     * Give player setup stick
     */
    public static void giveStick(Player player) {

        player.getInventory().addItem(
                createStick());
    }

    /*
     * Remove all setup sticks
     */
    public static void removeStick(Player player) {

        for (ItemStack item :
                player.getInventory().getContents()) {

            if (isStick(item)) {

                player.getInventory().remove(item);
            }
        }
    }
    
    
}