package com.eventfull.rollback;

import java.util.ArrayList;
import java.util.List;

import org.bukkit.Bukkit;
import org.bukkit.Chunk;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.block.BlockState;
import org.bukkit.block.Container;

import org.bukkit.block.data.BlockData;

import com.eventfull.Eventfull;

/*
 * SAFE region scanner (sync only)
 */
public class RegionScanner {

    public static RegionSnapshotTask scan(String name, RegionSelection sel) {

        World world = sel.getPos1().getWorld();

        int minX = Math.min(sel.getPos1().getBlockX(), sel.getPos2().getBlockX());
        int maxX = Math.max(sel.getPos1().getBlockX(), sel.getPos2().getBlockX());

        int minY = Math.min(sel.getPos1().getBlockY(), sel.getPos2().getBlockY());
        int maxY = Math.max(sel.getPos1().getBlockY(), sel.getPos2().getBlockY());

        int minZ = Math.min(sel.getPos1().getBlockZ(), sel.getPos2().getBlockZ());
        int maxZ = Math.max(sel.getPos1().getBlockZ(), sel.getPos2().getBlockZ());

        List<BlockSnapshot> list = new ArrayList<>();

        for (int x = minX; x <= maxX; x++) {
            for (int z = minZ; z <= maxZ; z++) {

                Chunk chunk = world.getChunkAt(x >> 4, z >> 4);

                if (!chunk.isLoaded()) {
                    chunk.load();
                }

                for (int y = minY; y <= maxY; y++) {

                    Block block = world.getBlockAt(x, y, z);

                    BlockData data = block.getBlockData();

                    BlockSnapshot snapshot =
                            new BlockSnapshot(
                                    x, y, z,
                                    block.getType(),
                                    data);

                    BlockState state = block.getState();

                    if (state instanceof Container container) {
                        snapshot.setInventoryContents(
                                container.getInventory().getContents());
                    }

                    list.add(snapshot);
                }
            }
        }

        return new RegionSnapshotTask(name, list);
    }
}