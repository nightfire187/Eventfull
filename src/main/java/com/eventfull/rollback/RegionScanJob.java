package com.eventfull.rollback;

import java.util.ArrayList;
import java.util.List;

import org.bukkit.Chunk;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.block.BlockState;
import org.bukkit.block.Container;
import org.bukkit.block.data.BlockData;

/*
 * Stateful tick-based scanner job
 */
public class RegionScanJob {

    private final String name;
    private final World world;

    private final int minX, maxX;
    private final int minY, maxY;
    private final int minZ, maxZ;

    private int x, y, z;

    private final List<BlockSnapshot> snapshots = new ArrayList<>();

    private boolean finished = false;

    public RegionScanJob(String name, World world,
                         int minX, int maxX,
                         int minY, int maxY,
                         int minZ, int maxZ) {

        this.name = name;
        this.world = world;

        this.minX = minX;
        this.maxX = maxX;

        this.minY = minY;
        this.maxY = maxY;

        this.minZ = minZ;
        this.maxZ = maxZ;

        this.x = minX;
        this.y = minY;
        this.z = minZ;
    }

    public boolean isFinished() {
        return finished;
    }

    public List<BlockSnapshot> getSnapshots() {
        return snapshots;
    }

    public String getName() {
        return name;
    }

    /*
     * Process a limited number of blocks per tick
     */
    public void tick(int budget) {

        int processed = 0;

        while (processed < budget && !finished) {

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

            snapshots.add(snapshot);

            advance();

            processed++;
        }
    }

    /*
     * Move scanning cursor
     */
    private void advance() {

        z++;

        if (z > maxZ) {
            z = minZ;
            y++;
        }

        if (y > maxY) {
            y = minY;
            x++;
        }

        if (x > maxX) {
            finished = true;
        }
    }
}