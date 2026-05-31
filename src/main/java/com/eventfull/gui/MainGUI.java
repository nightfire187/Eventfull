package com.eventfull.gui;

import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

/*

* Main plugin GUI
  */
  public class MainGUI {

  public static void open(Player player) {

   /*
    * Create inventory GUI
    */
   Inventory gui =
           Bukkit.createInventory(null,
                   27,
                   ChatColor.DARK_AQUA + "Eventfull");

   /*
    * Host Events button
    */
   ItemStack hostItem = new ItemStack(Material.DIAMOND_SWORD);

   ItemMeta hostMeta = hostItem.getItemMeta();

   hostMeta.setDisplayName(ChatColor.GREEN + "Host Event");

   hostItem.setItemMeta(hostMeta);

   gui.setItem(11, hostItem);

   /*
    * Join Events button
    */
   ItemStack joinItem = new ItemStack(Material.EMERALD);

   ItemMeta joinMeta = joinItem.getItemMeta();

   joinMeta.setDisplayName(ChatColor.AQUA + "Join Event");

   joinItem.setItemMeta(joinMeta);

   gui.setItem(15, joinItem);

   /*
    * Open GUI
    */
   player.openInventory(gui);

  }
  }
