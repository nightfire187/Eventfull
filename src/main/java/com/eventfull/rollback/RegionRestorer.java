package com.eventfull.rollback;

import java.io.File;
import java.util.List;

import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.World;

import org.bukkit.block.Block;
import org.bukkit.block.BlockState;

import org.bukkit.block.Container;

import org.bukkit.configuration.file.YamlConfiguration;

import org.bukkit.inventory.ItemStack;

import com.eventfull.Eventfull;

/*
 * Handles restoring regions
 */
public class RegionRestorer {

    /*
     * Restore region
     */
    public static void restoreRegion(
            String name,
            World world) {

        Bukkit.getScheduler()
                .runTask(
                        Eventfull.getInstance(),
                        () -> {

            try {

                restore(name, world);

            } catch (Exception e) {

                e.printStackTrace();
            }
        });
    }

    /*
     * Internal restore
     */
    private static void restore(
            String name,
            World world) {

        /*
         * File
         */
        File file = new File(
                Eventfull.getInstance()
                        .getDataFolder(),
                "rollback/saved_regions/"
                        + name + ".yml");

        /*
         * Missing file
         */
        if (!file.exists())
            return;

        /*
         * Load config
         */
        YamlConfiguration config =
                YamlConfiguration
                        .loadConfiguration(file);

        /*
         * Get blocks
         */
        if (!config.contains("blocks"))
            return;

        /*
         * Restore blocks
         */
        for (String key :
                config.getConfigurationSection(
                        "blocks").getKeys(false)) {

            int x =
                    config.getInt(
                            "blocks." + key + ".x");

            int y =
                    config.getInt(
                            "blocks." + key + ".y");

            int z =
                    config.getInt(
                            "blocks." + key + ".z");

            String materialName =
                    config.getString(
                            "blocks." + key
                                    + ".material");

            String data =
                    config.getString(
                            "blocks." + key
                                    + ".data");

            /*
             * Block
             */
            Block block =
                    world.getBlockAt(x, y, z);

            /*
             * Restore material
             */
            block.setType(
                    Material.valueOf(
                            materialName),
                    false);

            /*
             * Restore block data
             */
            block.setBlockData(
                    Bukkit.createBlockData(data),
                    false);

            /*
             * Restore inventories
             */
            if (config.contains(
                    "blocks." + key
                    + ".inventory")) {

                BlockState state =
                        block.getState();

                if (state instanceof Container container) {

                    List<ItemStack> items =
                            (List<ItemStack>)
                                    config.get(
                                            "blocks."
                                            + key
                                            + ".inventory");

                    container.getInventory()
                            .setContents(
                                    items.toArray(
                                            new ItemStack[0]));

                    container.update();
                }
            }
        }
    }
}
