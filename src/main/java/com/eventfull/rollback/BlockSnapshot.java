package com.eventfull.rollback;

import org.bukkit.Material;
import org.bukkit.block.data.BlockData;

import org.bukkit.inventory.ItemStack;

/*
 * Represents a saved block state
 */
public class BlockSnapshot {

    /*
     * Block coordinates
     */
    private final int x;
    private final int y;
    private final int z;

    /*
     * Block type
     */
    private final Material material;

    /*
     * Block data
     * IMPORTANT:
     * Stores block properties
     * Example:
     * facing direction
     * slab type
     * stair shape
     */
    private final String blockData;

    /*
     * Optional inventory contents
     * Used for:
     * chests
     * barrels
     * furnaces
     */
    private ItemStack[] inventoryContents;

    /*
     * Constructor
     */
    public BlockSnapshot(
            int x,
            int y,
            int z,
            Material material,
            BlockData blockData) {

        this.x = x;

        this.y = y;

        this.z = z;

        this.material = material;

        this.blockData =
                blockData.getAsString();
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public int getZ() {
        return z;
    }

    public Material getMaterial() {
        return material;
    }

    public String getBlockData() {
        return blockData;
    }

    public ItemStack[] getInventoryContents() {
        return inventoryContents;
    }

    public void setInventoryContents(
            ItemStack[] inventoryContents) {

        this.inventoryContents =
                inventoryContents;
    }
}