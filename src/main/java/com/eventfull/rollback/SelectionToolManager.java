package com.eventfull.rollback;

import java.util.Arrays;

import org.bukkit.ChatColor;
import org.bukkit.Material;

import org.bukkit.entity.Player;

import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import org.bukkit.persistence.PersistentDataType;

import com.eventfull.Eventfull;

/*
 * Gives selection tool
 */
public class SelectionToolManager {

    /*
     * Create selection stick
     */
    public static ItemStack createTool() {

        ItemStack item =
                new ItemStack(Material.STICK);

        ItemMeta meta =
                item.getItemMeta();

        meta.setDisplayName(
                ChatColor.GOLD
                + "stick stick");

        meta.setLore(
                Arrays.asList(
                        ChatColor.GRAY
                        + "Eventfull Selection Tool"));

        /*
         * Unique plugin tag
         */
        meta.getPersistentDataContainer().set(
                Eventfull.getSelectionToolKey(),
                PersistentDataType.STRING,
                "eventfull_tool");

        item.setItemMeta(meta);

        return item;
    }

    /*
     * Give tool
     */
    public static void giveTool(
            Player player) {

        player.getInventory().addItem(
                createTool());
    }
}
