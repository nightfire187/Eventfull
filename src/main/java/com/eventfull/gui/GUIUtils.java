package com.eventfull.gui;

import java.util.List;

import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

/*
 * Utility class for GUI item creation
 */
public class GUIUtils {

    public static ItemStack createItem(
            Material material,
            String name,
            List<String> lore) {

        ItemStack item = new ItemStack(material);
        ItemMeta meta = item.getItemMeta();

        if (meta == null)
            return item;

        meta.setDisplayName(ChatColor.translateAlternateColorCodes('&', name));

        meta.setLore(
                lore.stream()
                        .map(line -> ChatColor.translateAlternateColorCodes('&', line))
                        .toList()
        );

        item.setItemMeta(meta);

        return item;
    }
}
