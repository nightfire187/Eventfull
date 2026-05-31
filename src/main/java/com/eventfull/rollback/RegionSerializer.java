package com.eventfull.rollback;

import java.io.File;
import java.io.IOException;

import org.bukkit.Bukkit;
import org.bukkit.Chunk;
import org.bukkit.Material;
import org.bukkit.World;

import org.bukkit.block.Block;
import org.bukkit.block.BlockState;

import org.bukkit.block.Container;

import org.bukkit.configuration.file.YamlConfiguration;

import org.bukkit.inventory.ItemStack;

import com.eventfull.Eventfull;

/*
 * Handles saving/loading regions
 */
public class RegionSerializer {

    /*
     * Save region
     */
    public static void saveRegion(
            String name,
            RegionSelection selection) {

        /*
         * Region incomplete
         */
        if (!selection.isComplete())
            return;

        /*
         * Async save
         */
        Bukkit.getScheduler()
        .runTask(
                Eventfull.getInstance(),
                () -> {

    try {

        serializeRegion(name, selection);

        Bukkit.getLogger().info(
                "Region save complete: "
                        + name);

    } catch (Exception e) {

        e.printStackTrace();
    }
});
    }
    /*
     * Restore region
     */
    public static void restoreRegion(
            String name,
            RegionSelection selection) {

        Bukkit.getScheduler().runTask(
                Eventfull.getInstance(),
                () -> {

            try {

                deserializeRegion(name, selection);

                Bukkit.getLogger().info(
                        "Region restore complete: "
                                + name);

            } catch (Exception e) {

                e.printStackTrace();
            }
        });
    }

    /*
     * Internal serializer
     */
    private static void serializeRegion(
            String name,
            RegionSelection selection)
            throws IOException {

        /*
         * Get bounds
         */
        int minX = Math.min(
                selection.getPos1().getBlockX(),
                selection.getPos2().getBlockX());

        int maxX = Math.max(
                selection.getPos1().getBlockX(),
                selection.getPos2().getBlockX());

        int minY = Math.min(
                selection.getPos1().getBlockY(),
                selection.getPos2().getBlockY());

        int maxY = Math.max(
                selection.getPos1().getBlockY(),
                selection.getPos2().getBlockY());

        int minZ = Math.min(
                selection.getPos1().getBlockZ(),
                selection.getPos2().getBlockZ());

        int maxZ = Math.max(
                selection.getPos1().getBlockZ(),
                selection.getPos2().getBlockZ());

        /*
         * World
         */
        World world =
                selection.getPos1().getWorld();

        /*
         * Save file
         */
        File file = new File(
                Eventfull.getInstance()
                        .getDataFolder(),
                "rollback/saved_regions/"
                        + name + ".yml");

        /*
         * Config
         */
        YamlConfiguration config =
                new YamlConfiguration();

        /*
         * Block counter
         */
        int index = 0;

        /*
         * Loop region
         */
        for (int x = minX; x <= maxX; x++) {

            for (int y = minY; y <= maxY; y++) {

                for (int z = minZ; z <= maxZ; z++) {

                    /*
                     * Chunk safety
                     */
                    Chunk chunk =
                            world.getChunkAt(
                                    x >> 4,
                                    z >> 4);

                    /*
                     * Force load chunk
                     */
                    if (!chunk.isLoaded()) {

                        chunk.load();
                    }

                    /*
                     * Get block
                     */
                    Block block =
                            world.getBlockAt(
                                    x, y, z);

                    /*
                     * Skip air
                     * HUGE optimization
                     */
                    if (block.getType()
                            == Material.AIR)
                        continue;

                    /*
                     * Save block
                     */
                    config.set(
                            "blocks." + index + ".x",
                            x);

                    config.set(
                            "blocks." + index + ".y",
                            y);

                    config.set(
                            "blocks." + index + ".z",
                            z);

                    config.set(
                            "blocks." + index + ".material",
                            block.getType().name());

                    config.set(
                            "blocks." + index + ".data",
                            block.getBlockData()
                                    .getAsString());

                    /*
                     * TileEntity support
                     */
                    BlockState state =
                            block.getState();

                    /*
                     * Container support
                     */
                    if (state instanceof Container container) {

                        ItemStack[] contents =
                                container.getInventory()
                                        .getContents();

                        config.set(
                                "blocks." + index
                                + ".inventory",
                                contents);
                    }

                    index++;
                }
            }
        }

        /*
         * Save file
         */
        config.save(file);
    }
    /*
     * Internal restore system
     */
    private static void deserializeRegion(
            String name,
            RegionSelection selection)
            throws IOException {

        File file = new File(
                Eventfull.getInstance()
                        .getDataFolder(),
                "rollback/saved_regions/"
                        + name + ".yml");

        if (!file.exists())
            return;

        YamlConfiguration config =
                YamlConfiguration.loadConfiguration(file);

        World world =
                selection.getPos1().getWorld();

        if (!config.contains("blocks"))
            return;

        for (String key :
                config.getConfigurationSection("blocks")
                        .getKeys(false)) {

            int x = config.getInt(
                    "blocks." + key + ".x");

            int y = config.getInt(
                    "blocks." + key + ".y");

            int z = config.getInt(
                    "blocks." + key + ".z");

            String materialName =
                    config.getString(
                            "blocks." + key + ".material");

            String data =
                    config.getString(
                            "blocks." + key + ".data");

            Block block =
                    world.getBlockAt(x, y, z);

            Material material =
                    Material.valueOf(materialName);

            block.setType(material, false);

            if (data != null) {

                block.setBlockData(
                        Bukkit.createBlockData(data),
                        false);
            }

            /*
             * Restore container inventories
             */
            BlockState state =
                    block.getState();

            if (state instanceof Container container) {

                ItemStack[] contents =
                        ((java.util.List<ItemStack>)
                                config.get(
                                        "blocks."
                                        + key
                                        + ".inventory"))
                                .toArray(new ItemStack[0]);

                container.getInventory()
                        .setContents(contents);

                container.update();
            }
        }
    }
}